package w0;

/* loaded from: classes12.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ boolean f387919d;

    /* renamed from: e */
    public final /* synthetic */ m3 f387920e;

    /* renamed from: f */
    public final /* synthetic */ boolean f387921f;

    /* renamed from: g */
    public final /* synthetic */ x0.q1 f387922g;

    /* renamed from: h */
    public final /* synthetic */ boolean f387923h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(boolean z16, m3 m3Var, boolean z17, x0.q1 q1Var, boolean z18) {
        super(3);
        this.f387919d = z16;
        this.f387920e = m3Var;
        this.f387921f = z17;
        this.f387922g = q1Var;
        this.f387923h = z18;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(1478351300);
        x0.c2 c2VarA = x0.d.a(y0Var, 0);
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            j1.o1 o1Var = new j1.o1(j1.c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(o1Var);
            objY = o1Var;
        }
        y0Var.o(false);
        kotlinx.coroutines.x0 x0Var = ((j1.o1) objY).f275755d;
        y0Var.o(false);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        v1.t tVarB = u2.s.b(pVar, false, new g3(this.f387923h, this.f387919d, this.f387921f, this.f387920e, x0Var));
        boolean z16 = this.f387919d;
        x0.y1 y1Var = z16 ? x0.y1.Vertical : x0.y1.Horizontal;
        boolean z17 = this.f387923h;
        boolean z18 = !z17;
        if ((y0Var.i(androidx.compose.ui.platform.m2.f6326k) == i3.s.Rtl) && !z16) {
            z18 = !z18;
        }
        m3 m3Var = this.f387920e;
        v1.t tVarP = i3.b(tVarB, z16).p(x0.d3.b(pVar, m3Var, y1Var, c2VarA, this.f387921f, z18, this.f387922g, m3Var.f387983b)).p(new o3(m3Var, z17, z16, c2VarA));
        y0Var.o(false);
        return tVarP;
    }
}
