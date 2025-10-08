package m5;

import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static long f302610a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f302611b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f302612c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f302613d;

    public static void a(String str, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f302612c == null) {
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f302612c == null) {
                f302612c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f302612c.invoke(null, Long.valueOf(f302610a), str, Integer.valueOf(i16));
        } catch (Exception e16) {
            c("asyncTraceBegin", e16);
        }
    }

    public static void b(String str, int i16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f302613d == null) {
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f302613d == null) {
                f302613d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f302613d.invoke(null, Long.valueOf(f302610a), str, Integer.valueOf(i16));
        } catch (Exception e16) {
            c("asyncTraceEnd", e16);
        }
    }

    public static void c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    public static boolean d() {
        try {
            if (f302611b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        try {
            if (f302611b == null) {
                f302610a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f302611b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f302611b.invoke(null, Long.valueOf(f302610a))).booleanValue();
        } catch (Exception e16) {
            c("isTagEnabled", e16);
            return false;
        }
    }
}
