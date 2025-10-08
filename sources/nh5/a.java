package nh5;

/* loaded from: classes8.dex */
public abstract class a {
    public static void a(int i16, int i17) {
        b(null, new Integer(i16), new Integer(i17));
    }

    public static void b(String str, Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return;
        }
        if (obj == null || !obj.equals(obj2)) {
            h(i(str, obj, obj2));
            throw null;
        }
    }

    public static void c(String str, boolean z16) {
        g(str, !z16);
    }

    public static void d(String str, Object obj) {
        g(str, obj != null);
    }

    public static void e(Object obj, Object obj2) {
        if (obj != obj2) {
            return;
        }
        h("expected not same");
        throw null;
    }

    public static void f(Object obj, Object obj2) {
        if (obj == obj2) {
            return;
        }
        h("expected same:<" + obj + "> was not:<" + obj2 + ">");
        throw null;
    }

    public static void g(String str, boolean z16) {
        if (z16) {
            return;
        }
        h(str);
        throw null;
    }

    public static void h(String str) {
        throw new b(str);
    }

    public static String i(String str, Object obj, Object obj2) {
        return (str != null ? str.concat(" ") : "") + "expected:<" + obj + "> but was:<" + obj2 + ">";
    }
}
