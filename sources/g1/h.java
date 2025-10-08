package g1;

/* loaded from: classes12.dex */
public final class h extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f234837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3.e f234838e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f234839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(boolean z16, h3.e eVar, boolean z17) {
        super(3);
        this.f234837d = z16;
        this.f234838e = eVar;
        this.f234839f = z17;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(-1538687176);
        long j16 = ((j1) y0Var.i(l1.f234864a)).f234854a;
        int i16 = v1.t.f377779a1;
        v1.t tVarP = composed.p(x1.j.b(v1.p.f377778d, new g(j16, this.f234837d, this.f234838e, this.f234839f)));
        y0Var.o(false);
        return tVarP;
    }
}
