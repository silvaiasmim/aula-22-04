import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import db.DB;
import java.sql.Connection;
public class Program {
    public static void main(String[] agrs){
        Connection conn = null;

        Statement st = null;
        ResultSet rs = null;

        try {
            conn = DB.getConnection();

            st = conn.createStatement();

            rs = st.executeQuery("select * from department");

            while (rs.next()){
                System.out.println(rs.getInt("Id") + "_" + rs.getString("Name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
