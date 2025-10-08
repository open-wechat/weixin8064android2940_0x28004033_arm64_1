package eb5;

/* loaded from: classes14.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f220222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wa5.l f220223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f220224f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f220225g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f220226h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ wa5.n f220227i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f220228m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220229n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ wa5.v f220230o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(a1 a1Var, wa5.l lVar, float f16, float f17, float f18, wa5.n nVar, long j16, wa5.v vVar, wa5.v vVar2) {
        super(0);
        this.f220222d = a1Var;
        this.f220223e = lVar;
        this.f220224f = f16;
        this.f220225g = f17;
        this.f220226h = f18;
        this.f220227i = nVar;
        this.f220228m = j16;
        this.f220229n = vVar;
        this.f220230o = vVar2;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f220222d.f220152b);
        sb6.append(". rollback. focus=");
        wa5.l lVar = this.f220223e;
        sb6.append(lVar != null ? wa5.m.e(lVar.f390253a) : null);
        sb6.append(". currentScale=");
        sb6.append(wa5.b.c(this.f220224f, 4));
        sb6.append(", minScale=");
        sb6.append(wa5.b.c(this.f220225g, 4));
        sb6.append(", maxScale=");
        sb6.append(wa5.b.c(this.f220226h, 4));
        sb6.append(", userOffsetBoundsRect=");
        sb6.append(wa5.o.e(this.f220227i));
        sb6.append(", currentUserOffset=");
        sb6.append(wa5.m.e(this.f220228m));
        sb6.append(", currentUserTransform=");
        sb6.append(wa5.w.c(this.f220229n));
        sb6.append(", newUserTransform=");
        sb6.append(wa5.w.c(this.f220230o));
        return sb6.toString();
    }
}
