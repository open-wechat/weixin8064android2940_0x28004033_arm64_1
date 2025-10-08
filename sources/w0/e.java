package w0;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f387868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a2.a1 f387869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2.r f387870f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(float f16, a2.a1 a1Var, a2.r rVar) {
        super(3);
        this.f387868d = f16;
        this.f387869e = a1Var;
        this.f387870f = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-1498088849);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i16 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            objY = new q2.y1();
            y0Var.g0(objY);
        }
        y0Var.o(false);
        int i17 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        a2.r rVar = this.f387870f;
        v1.t tVarP = composed.p(x1.j.b(pVar, new d(this.f387868d, this.f387869e, (q2.y1) objY, rVar)));
        y0Var.o(false);
        return tVarP;
    }
}
