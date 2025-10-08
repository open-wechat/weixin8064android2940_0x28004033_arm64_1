package io.flutter;

/* loaded from: classes12.dex */
public class Log {
    public static int ASSERT = 7;
    public static int DEBUG = 3;
    public static int ERROR = 6;
    public static int INFO = 4;
    public static int VERBOSE = 2;
    public static int WARN = 5;
    private static Delegate logDelegate = null;
    private static int logLevel = 3;

    public interface Delegate {
        void d(String str, String str2);

        void d(String str, String str2, Throwable th6);

        void e(String str, String str2);

        void e(String str, String str2, Throwable th6);

        void i(String str, String str2);

        void i(String str, String str2, Throwable th6);

        void println(int i16, String str, String str2);

        void v(String str, String str2);

        void v(String str, String str2, Throwable th6);

        void w(String str, String str2);

        void w(String str, String str2, Throwable th6);

        void wtf(String str, String str2);

        void wtf(String str, String str2, Throwable th6);
    }

    public static void d(String str, String str2) {
        Delegate delegate;
        if (logLevel <= 3 && (delegate = logDelegate) != null) {
            delegate.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        Delegate delegate = logDelegate;
        if (delegate != null) {
            delegate.e(str, str2);
        }
    }

    public static String getStackTraceString(Throwable th6) {
        return android.util.Log.getStackTraceString(th6);
    }

    public static void i(String str, String str2) {
        Delegate delegate;
        if (logLevel <= 4 && (delegate = logDelegate) != null) {
            delegate.i(str, str2);
        }
    }

    public static void println(int i16, String str, String str2) {
        Delegate delegate;
        if (logLevel <= i16 && (delegate = logDelegate) != null) {
            delegate.println(i16, str, str2);
        }
    }

    public static void setLogDelegate(Delegate delegate) {
        logDelegate = delegate;
    }

    public static void setLogLevel(int i16) {
        logLevel = i16;
    }

    public static void v(String str, String str2) {
        Delegate delegate;
        if (logLevel <= 2 && (delegate = logDelegate) != null) {
            delegate.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        Delegate delegate = logDelegate;
        if (delegate != null) {
            delegate.w(str, str2);
        }
    }

    public static void wtf(String str, String str2) {
        Delegate delegate = logDelegate;
        if (delegate != null) {
            delegate.wtf(str, str2);
        } else {
            android.util.Log.wtf(str, str2);
        }
    }

    public static void e(String str, String str2, Throwable th6) {
        Delegate delegate = logDelegate;
        if (delegate != null) {
            delegate.e(str, str2, th6);
        }
    }

    public static void w(String str, String str2, Throwable th6) {
        Delegate delegate = logDelegate;
        if (delegate != null) {
            delegate.w(str, str2, th6);
        }
    }

    public static void d(String str, String str2, Throwable th6) {
        Delegate delegate;
        if (logLevel <= 3 && (delegate = logDelegate) != null) {
            delegate.d(str, str2, th6);
        }
    }

    public static void i(String str, String str2, Throwable th6) {
        Delegate delegate;
        if (logLevel <= 4 && (delegate = logDelegate) != null) {
            delegate.i(str, str2, th6);
        }
    }

    public static void v(String str, String str2, Throwable th6) {
        Delegate delegate;
        if (logLevel <= 2 && (delegate = logDelegate) != null) {
            delegate.v(str, str2, th6);
        }
    }

    public static void wtf(String str, String str2, Throwable th6) {
        Delegate delegate = logDelegate;
        if (delegate != null) {
            delegate.wtf(str, str2, th6);
        } else {
            android.util.Log.wtf(str, str2, th6);
        }
    }
}
