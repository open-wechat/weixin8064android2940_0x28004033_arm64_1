package org.chromium.base;

import java.util.Locale;

/* loaded from: classes11.dex */
public class Log {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    private Log() {
    }

    public static void d(String str, String str2, Object... objArr) {
        isDebug();
    }

    public static void e(String str, String str2, Object... objArr) {
        formatLog(str2, getThrowableToLog(objArr), objArr);
        normalizeTag(str);
    }

    private static String formatLog(String str, Throwable th6, Object... objArr) {
        return objArr != null ? ((th6 != null || objArr.length <= 0) && objArr.length <= 1) ? str : String.format(Locale.US, str, objArr) : str;
    }

    private static String formatLogWithStack(String str, Throwable th6, Object... objArr) {
        return "[" + getCallOrigin() + "] " + formatLog(str, th6, objArr);
    }

    private static String getCallOrigin() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Log.class.getName();
        int i16 = 0;
        while (true) {
            if (i16 >= stackTrace.length) {
                break;
            }
            if (stackTrace[i16].getClassName().equals(name)) {
                i16 += 3;
                break;
            }
            i16++;
        }
        return stackTrace[i16].getFileName() + ":" + stackTrace[i16].getLineNumber();
    }

    public static String getStackTraceString(Throwable th6) {
        return android.util.Log.getStackTraceString(th6);
    }

    private static Throwable getThrowableToLog(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    public static void i(String str, String str2, Object... objArr) {
        formatLog(str2, getThrowableToLog(objArr), objArr);
        normalizeTag(str);
    }

    private static boolean isDebug() {
        return true;
    }

    public static boolean isLoggable(String str, int i16) {
        isDebug();
        if (i16 <= 4) {
            return false;
        }
        return android.util.Log.isLoggable(str, i16);
    }

    public static String normalizeTag(String str) {
        return "cr_" + str;
    }

    public static void v(String str, String str2, Object... objArr) {
        isDebug();
    }

    public static void w(String str, String str2, Object... objArr) {
        formatLog(str2, getThrowableToLog(objArr), objArr);
        normalizeTag(str);
    }

    public static void wtf(String str, String str2, Object... objArr) {
        Throwable throwableToLog = getThrowableToLog(objArr);
        String log = formatLog(str2, throwableToLog, objArr);
        String strNormalizeTag = normalizeTag(str);
        if (throwableToLog != null) {
            android.util.Log.wtf(strNormalizeTag, log, throwableToLog);
        } else {
            android.util.Log.wtf(strNormalizeTag, log);
        }
    }

    public static void e(String str, String str2) {
        normalizeTag(str);
    }

    public static void i(String str, String str2) {
        normalizeTag(str);
    }

    public static void w(String str, String str2) {
        normalizeTag(str);
    }

    public static void e(String str, String str2, Throwable th6) {
        normalizeTag(str);
    }

    public static void i(String str, String str2, Throwable th6) {
        normalizeTag(str);
    }

    public static void w(String str, String str2, Throwable th6) {
        normalizeTag(str);
    }

    public static void e(String str, String str2, Object obj) {
        e(str, str2, obj);
    }

    public static void i(String str, String str2, Object obj) {
        i(str, str2, obj);
    }

    public static void w(String str, String str2, Object obj) {
        w(str, str2, obj);
    }

    public static void e(String str, String str2, Object obj, Object obj2) {
        e(str, str2, obj, obj2);
    }

    public static void i(String str, String str2, Object obj, Object obj2) {
        i(str, str2, obj, obj2);
    }

    public static void w(String str, String str2, Object obj, Object obj2) {
        w(str, str2, obj, obj2);
    }
}
