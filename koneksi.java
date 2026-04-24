import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class koneksi { // Pastikan nama class sama dengan nama file
    public static Connection getKoneksi() {
        Connection kon = null;
        try {
            // Baris ini memanggil Driver yang baru saja kamu Add JAR tadi
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            // Nama database kamu: nilai
            String url = "jdbc:mysql://localhost:3306/nilai"; 
            String user = "root";
            String pass = ""; 
            
            kon = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi Berhasil!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Koneksi: " + e.getMessage());
        }
        return kon;
    }
}