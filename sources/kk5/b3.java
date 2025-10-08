package kk5;

/* loaded from: classes14.dex */
public abstract class b3 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final o0 a(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        if (o0Var instanceof a3) {
            return ((a3) o0Var).i0();
        }
        return null;
    }

    public static final c3 b(c3 c3Var, o0 origin) {
        kotlin.jvm.internal.o.g(c3Var, "<this>");
        kotlin.jvm.internal.o.g(origin, "origin");
        return c(c3Var, a(origin));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final c3 c(c3 c3Var, o0 o0Var) {
        kotlin.jvm.internal.o.g(c3Var, "<this>");
        if (c3Var instanceof a3) {
            return c(((a3) c3Var).N(), o0Var);
        }
        if (o0Var == null || kotlin.jvm.internal.o.b(o0Var, c3Var)) {
            return c3Var;
        }
        if (c3Var instanceof z0) {
            return new c1((z0) c3Var, o0Var);
        }
        if (c3Var instanceof e0) {
            return new g0((e0) c3Var, o0Var);
        }
        throw new oh5.j();
    }
}
