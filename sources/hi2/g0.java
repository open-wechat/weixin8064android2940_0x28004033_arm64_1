package hi2;

/* loaded from: classes2.dex */
public final class g0 {
    public g0(kotlin.jvm.internal.i iVar) {
    }

    public static void a(g0 g0Var, a0 source, kotlinx.coroutines.x0 x0Var, androidx.lifecycle.y yVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            x0Var = null;
        }
        if ((i16 & 4) != 0) {
            yVar = null;
        }
        g0Var.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        y1 y1Var = (y1) ((oh5.n) a1.f261754s).getValue();
        y1Var.getClass();
        if (x0Var == null) {
            x0Var = y1Var.getLifecycleScope();
        }
        kotlinx.coroutines.l.d(x0Var, null, null, new x1(yVar, source, null), 3, null);
    }
}
