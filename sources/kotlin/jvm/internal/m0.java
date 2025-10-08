package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class m0 {
    public static Collection a(Object obj) {
        if ((obj instanceof ei5.a) && !(obj instanceof ei5.b)) {
            j(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e16) {
            o.l(e16, m0.class.getName());
            throw e16;
        }
    }

    public static List b(Object obj) {
        if ((obj instanceof ei5.a) && !(obj instanceof ei5.d)) {
            j(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e16) {
            o.l(e16, m0.class.getName());
            throw e16;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof ei5.a) && !(obj instanceof ei5.f)) {
            j(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e16) {
            o.l(e16, m0.class.getName());
            throw e16;
        }
    }

    public static Set d(Object obj) {
        if ((obj instanceof ei5.a) && !(obj instanceof ei5.g)) {
            j(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e16) {
            o.l(e16, m0.class.getName());
            throw e16;
        }
    }

    public static Object e(Object obj, int i16) {
        if (obj == null || f(obj, i16)) {
            return obj;
        }
        j(obj, "kotlin.jvm.functions.Function" + i16);
        throw null;
    }

    public static boolean f(Object obj, int i16) {
        if (obj instanceof oh5.b) {
            return (obj instanceof k ? ((k) obj).getArity() : obj instanceof di5.a ? 0 : obj instanceof di5.l ? 1 : obj instanceof di5.p ? 2 : obj instanceof di5.q ? 3 : obj instanceof di5.r ? 4 : obj instanceof di5.s ? 5 : obj instanceof di5.t ? 6 : obj instanceof di5.u ? 7 : obj instanceof di5.v ? 8 : obj instanceof di5.w ? 9 : obj instanceof di5.b ? 10 : obj instanceof di5.c ? 11 : obj instanceof di5.d ? 12 : obj instanceof di5.e ? 13 : obj instanceof di5.f ? 14 : obj instanceof di5.g ? 15 : obj instanceof di5.h ? 16 : obj instanceof di5.i ? 17 : obj instanceof di5.j ? 18 : obj instanceof di5.k ? 19 : obj instanceof di5.m ? 20 : obj instanceof di5.n ? 21 : obj instanceof di5.o ? 22 : -1) == i16;
        }
        return false;
    }

    public static boolean g(Object obj) {
        return (obj instanceof List) && (!(obj instanceof ei5.a) || (obj instanceof ei5.d));
    }

    public static boolean h(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof ei5.a) || (obj instanceof ei5.f));
    }

    public static boolean i(Object obj) {
        return (obj instanceof Set) && (!(obj instanceof ei5.a) || (obj instanceof ei5.g));
    }

    public static void j(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        o.l(classCastException, m0.class.getName());
        throw classCastException;
    }
}
