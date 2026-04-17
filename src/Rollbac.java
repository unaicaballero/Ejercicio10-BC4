import java.sql.*;
import java.util.Scanner;

public class Rollbac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String password = "ribera";

        try (Connection conexion = DriverManager.getConnection(url, usuario, password)) {

            //Desactivar autocommit
            conexion.setAutoCommit(false);

            String sql = "INSERT INTO EJEMPLOCONEXION (id, nombre, salario) VALUES (?,?,?)";
            PreparedStatement ps = conexion.prepareStatement(sql);

            System.out.println("¿Cuántos empleados quieres insertar?");
            int cantidad = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < cantidad; i++) {
                System.out.println("Empleado " + (i + 1));

                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Nombre: ");
                String nombre = sc.nextLine();

                System.out.print("Salario: ");
                double salario = sc.nextDouble();
                sc.nextLine();

                ps.setInt(1, id);
                ps.setString(2, nombre);
                ps.setDouble(3, salario);

                ps.executeUpdate();
            }

            //Hacemos commit si funciona
            conexion.commit();
            System.out.println("Todos los empleados insertados correctamente");

        } catch (SQLException e) {
            System.out.println("Error detectado, haciendo rollback: " + e.getMessage());

            try {
                //Si falla algo rollback
                Connection conexion = DriverManager.getConnection(url, usuario, password);
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback: " + ex.getMessage());
            }
        }
    }
}