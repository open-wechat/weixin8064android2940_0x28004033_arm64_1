package a1;

/* loaded from: classes12.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var) {
        super(1);
        this.f178d = f1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        androidx.compose.foundation.lazy.layout.t tVar;
        float f16 = -((Number) obj).floatValue();
        f1 f1Var = this.f178d;
        if ((f16 >= 0.0f || f1Var.f206o) && (f16 <= 0.0f || f1Var.f205n)) {
            if (!(Math.abs(f1Var.f195d) <= 0.5f)) {
                throw new IllegalStateException(("entered drag with non-zero pending scroll: " + f1Var.f195d).toString());
            }
            float f17 = f1Var.f195d + f16;
            f1Var.f195d = f17;
            if (Math.abs(f17) > 0.5f) {
                float f18 = f1Var.f195d;
                o2.p1 p1Var = f1Var.f201j;
                if (p1Var != null) {
                    ((q2.w) p1Var).i();
                }
                boolean z16 = f1Var.f197f;
                if (z16) {
                    float f19 = f18 - f1Var.f195d;
                    if (z16) {
                        h0 h0VarF = f1Var.f();
                        if (!h0VarF.b().isEmpty()) {
                            boolean z17 = f19 < 0.0f;
                            int i16 = z17 ? ((q0) ((n) ph5.n0.g0(h0VarF.b()))).f296b + 1 : ((q0) ((n) ph5.n0.V(h0VarF.b()))).f296b - 1;
                            if (i16 != f1Var.f198g) {
                                if (i16 >= 0 && i16 < h0VarF.a()) {
                                    if (f1Var.f200i != z17 && (tVar = f1Var.f199h) != null) {
                                        tVar.cancel();
                                    }
                                    f1Var.f200i = z17;
                                    f1Var.f198g = i16;
                                    f1Var.f199h = f1Var.f207p.a(i16, f1Var.f204m);
                                }
                            }
                        }
                    }
                }
            }
            if (Math.abs(f1Var.f195d) > 0.5f) {
                f16 -= f1Var.f195d;
                f1Var.f195d = 0.0f;
            }
        } else {
            f16 = 0.0f;
        }
        return Float.valueOf(-f16);
    }
}
