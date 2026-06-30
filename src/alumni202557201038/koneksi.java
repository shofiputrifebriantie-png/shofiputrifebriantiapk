/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alumni202557201038;
import com.mysql.cj.jdbc.ConnectionImpl;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ACER
 */
public class koneksi {
//Mendeklarasi variabel koneksi sebagai static agar bisa  mana saja didalam class
private static Connection mysqlconfig;

//Methoad static untuk membuka koneksi ke database MySQL
public static Connection konek() {
    
    try{
    // URL koneksi ke database: jdbc:mysql://[host]:[port]/[nama_database]
    String url= "jdbc:mysql://localhost:3306/alumni202557201038";
    
    //Username database 
    String user = "root";
    
    //Pasword database
    String pass = "";
    
    // Membuka koneksi ke databse dan menyimpannya divariabel mysqlconfig
    mysqlconfig = DriverManager.getConnection(url, user, pass);
            
    } catch (SQLException sQLException){
     // menampilkan pesan eror jika koneksi gagal
        System.err.println(sQLException.getMessage());
    }
    
    //mengembalikan objek koneksi (bisa null jika gagal)
    return mysqlconfig;
}
}
