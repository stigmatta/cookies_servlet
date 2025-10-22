package com.example.cookies;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.RequestDispatcher;
import java.io.IOException;

@WebServlet("/set-theme")
public class ThemeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            RequestDispatcher dispatcher = request.getRequestDispatcher("/theme.html");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            response.getWriter().println("Error loading page: " + e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
 {
        String theme = request.getParameter("theme");
        if (theme == null) theme = "light";

        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(7 * 24 * 60 * 60);
        cookie.setPath("/");
        response.addCookie(cookie);

        response.setStatus(HttpServletResponse.SC_OK);
    }
}
