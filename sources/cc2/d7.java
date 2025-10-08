package cc2;

/* loaded from: classes.dex */
public interface d7 {
    static kotlinx.coroutines.q2 a(d7 d7Var, th5.l context, kotlinx.coroutines.z0 start, di5.p block, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: viewScopeLaunch");
        }
        if ((i16 & 1) != 0) {
            context = th5.m.f364638d;
        }
        if ((i16 & 2) != 0) {
            start = kotlinx.coroutines.z0.DEFAULT;
        }
        m8 m8Var = (m8) d7Var;
        m8Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return ld2.u.m(m8Var.f22446a, context, start, block);
    }
}
