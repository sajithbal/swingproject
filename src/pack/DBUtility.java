/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pack;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author csestaff
 */
public class DBUtility {
    
    public static Connection getConnection()
    {
        try {
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/lms","root","root@123");
            return con;
        } catch (SQLException ex) {
            Logger.getLogger(DBUtility.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
        
    }
    
}
