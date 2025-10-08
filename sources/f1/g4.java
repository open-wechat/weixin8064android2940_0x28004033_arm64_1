package f1;

/* loaded from: classes12.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f225041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1.y0 f225042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c3.e0 f225043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f225044g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f225045h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c3.v f225046i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h5 f225047m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f225048n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(c5 c5Var, g1.y0 y0Var, c3.e0 e0Var, boolean z16, boolean z17, c3.v vVar, h5 h5Var, di5.l lVar) {
        super(3);
        this.f225041d = c5Var;
        this.f225042e = y0Var;
        this.f225043f = e0Var;
        this.f225044g = z16;
        this.f225045h = z17;
        this.f225046i = vVar;
        this.f225047m = h5Var;
        this.f225048n = lVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        v1.t composed = (v1.t) obj;
        ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(composed, "$this$composed");
        j1.y0 y0Var = (j1.y0) ((j1.o) obj2);
        y0Var.U(58482146);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        if (objY == j1.n.f275719a) {
            objY = new g1.i1();
            y0Var.g0(objY);
        }
        y0Var.o(false);
        e4 e4Var = new e4(this.f225041d, this.f225042e, this.f225043f, this.f225044g, this.f225045h, (g1.i1) objY, this.f225046i, this.f225047m, null, this.f225048n, 256, null);
        v1.p pVar = v1.p.f377778d;
        f4 f4Var = new f4(e4Var);
        p2.f fVar = j2.f.f276124a;
        v1.t tVarA = androidx.compose.ui.platform.f3.a(pVar, androidx.compose.ui.platform.e3.f6234d, new j2.d(f4Var, null));
        y0Var.o(false);
        return tVarA;
    }
}
