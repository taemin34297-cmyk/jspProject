package booklist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class BookStore {
    Connection con;
    Statement stmt; 
    
    public void setConnection() {
        String url = "jdbc:oracle:thin:@localhost:1521:XE";
        String userid = "madang";
        String pwd = "madang";

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            System.out.println("드라이버 로드 성공");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        try {
            System.out.println("데이터베이스 연결 준비...");
            con = DriverManager.getConnection(url, userid, pwd);
            System.out.println("데이터베이스 연결 성공...");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void getBookList() {
        String query = "SELECT * FROM Book"; 
        try {
            stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("BOOK NO \tBOOK NAME \t\tPUBLISHER \tPRICE");

            while (rs.next()) {
                System.out.print("\t" + rs.getInt(1));
                System.out.print("\t" + rs.getString(2));
                System.out.print("\t\t" + rs.getString(3));
                System.out.println("\t" + rs.getInt(4));
            }
            System.out.println();

            String query1 = "SELECT * FROM CUSTOMER";
            rs = stmt.executeQuery(query1);
           
            System.out.println("CUSTID \tNAME \tADDRESS \tPHONE");

            while (rs.next()) {
                System.out.print("\t" + rs.getInt(1));
                System.out.print("\t" + rs.getString(2));
                System.out.print("\t" + rs.getString(3));
                System.out.println("\t" + rs.getString(4));
            }  
            con.close();
        } 
        catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
		
	}
