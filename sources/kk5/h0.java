package kk5;

/* loaded from: classes14.dex */
public abstract class h0 {
    public static final e0 a(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        c3 c3VarZ0 = o0Var.z0();
        kotlin.jvm.internal.o.e(c3VarZ0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return (e0) c3VarZ0;
    }

    public static final boolean b(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        return o0Var.z0() instanceof e0;
    }

    public static final z0 c(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        c3 c3VarZ0 = o0Var.z0();
        if (c3VarZ0 instanceof e0) {
            return ((e0) c3VarZ0).f291144e;
        }
        if (c3VarZ0 instanceof z0) {
            return (z0) c3VarZ0;
        }
        throw new oh5.j();
    }

    public static final z0 d(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<this>");
        c3 c3VarZ0 = o0Var.z0();
        if (c3VarZ0 instanceof e0) {
            return ((e0) c3VarZ0).f291145f;
        }
        if (c3VarZ0 instanceof z0) {
            return (z0) c3VarZ0;
        }
        throw new oh5.j();
    }
}
