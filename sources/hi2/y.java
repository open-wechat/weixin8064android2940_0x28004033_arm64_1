package hi2;

/* loaded from: classes2.dex */
public interface y {
    static void I0(y yVar, q event, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        a1 a1Var = (a1) yVar;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(event, "event");
        d05.e.launch$default(a1Var, null, null, new i0(a1Var, event, null), 3, null);
    }

    static void i2(y yVar, long j16, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteById");
        }
        a1 a1Var = (a1) yVar;
        a1Var.getClass();
        d05.e.launch$default(a1Var, null, null, new j0(j16, a1Var, null), 3, null);
    }
}
