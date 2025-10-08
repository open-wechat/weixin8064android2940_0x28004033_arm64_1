package h1;

/* loaded from: classes12.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public static final l4 f257577d = new l4();

    public l4() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v0.c2 animateFloat = (v0.c2) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(animateFloat, "$this$animateFloat");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-1079955085);
        k0 k0Var = k0.Focused;
        k0 k0Var2 = k0.UnfocusedEmpty;
        v0.d2 d2Var = (v0.d2) animateFloat;
        boolean zA = d2Var.a(k0Var, k0Var2);
        v0.h0 h0Var = v0.h0.f377467a;
        Object objD = zA ? v0.p.d(67, 0, h0Var, 2, null) : (d2Var.a(k0Var2, k0Var) || d2Var.a(k0.UnfocusedNotEmpty, k0Var2)) ? new v0.u2(83, 67, h0Var) : v0.p.c(0.0f, 0.0f, null, 7, null);
        y0Var.o(false);
        return objD;
    }
}
