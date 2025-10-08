package w0;

/* loaded from: classes12.dex */
public final class q extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f388024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f388025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2.h f388026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f388027g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(boolean z16, String str, u2.h hVar, di5.a aVar) {
        super(3);
        this.f388024d = z16;
        this.f388025e = str;
        this.f388026f = hVar;
        this.f388027g = aVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-756081143);
        int i16 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        r1 r1Var = (r1) y0Var.i(v1.f388074a);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i17 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = new y0.p();
            y0Var.g0(objY);
        }
        y0Var.o(false);
        v1.t tVarB = d0.b(pVar, (y0.o) objY, r1Var, this.f388024d, this.f388025e, this.f388026f, this.f388027g);
        y0Var.o(false);
        return tVarB;
    }
}
