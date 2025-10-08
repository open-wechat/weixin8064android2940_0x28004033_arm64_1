package kotlin.jvm.internal;

import java.util.Arrays;

/* loaded from: classes11.dex */
public abstract class o {
    public static boolean a(Float f16, float f17) {
        return f16 != null && f16.floatValue() == f17;
    }

    public static boolean b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException(str + " must not be null");
        l(illegalStateException, o.class.getName());
        throw illegalStateException;
    }

    public static void d(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        l(nullPointerException, o.class.getName());
        throw nullPointerException;
    }

    public static void e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        l(nullPointerException, o.class.getName());
        throw nullPointerException;
    }

    public static void f(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str + " must not be null");
        l(nullPointerException, o.class.getName());
        throw nullPointerException;
    }

    public static void g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(k(str));
        l(nullPointerException, o.class.getName());
        throw nullPointerException;
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(k(str));
        l(illegalArgumentException, o.class.getName());
        throw illegalArgumentException;
    }

    public static int i(int i16, int i17) {
        if (i16 < i17) {
            return -1;
        }
        return i16 == i17 ? 0 : 1;
    }

    public static int j(long j16, long j17) {
        if (j16 < j17) {
            return -1;
        }
        return j16 == j17 ? 0 : 1;
    }

    public static String k(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = o.class.getName();
        int i16 = 0;
        while (!stackTrace[i16].getClassName().equals(name)) {
            i16++;
        }
        while (stackTrace[i16].getClassName().equals(name)) {
            i16++;
        }
        StackTraceElement stackTraceElement = stackTrace[i16];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static Throwable l(Throwable th6, String str) {
        StackTraceElement[] stackTrace = th6.getStackTrace();
        int length = stackTrace.length;
        int i16 = -1;
        for (int i17 = 0; i17 < length; i17++) {
            if (str.equals(stackTrace[i17].getClassName())) {
                i16 = i17;
            }
        }
        th6.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i16 + 1, length));
        return th6;
    }

    public static String m(String str, Object obj) {
        return str + obj;
    }

    public static void n() {
        oh5.e eVar = new oh5.e();
        l(eVar, o.class.getName());
        throw eVar;
    }

    public static void o(String str) {
        oh5.e0 e0Var = new oh5.e0("lateinit property " + str + " has not been initialized");
        l(e0Var, o.class.getName());
        throw e0Var;
    }
}
