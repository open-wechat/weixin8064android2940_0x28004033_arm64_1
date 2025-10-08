package q2;

/* loaded from: classes12.dex */
public final class m implements x1.b {

    /* renamed from: a, reason: collision with root package name */
    public final i3.f f332419a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f332420b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c1 f332421c;

    public m(o oVar, c1 c1Var) {
        this.f332420b = oVar;
        this.f332421c = c1Var;
        this.f332419a = oVar.f332453d.f332354h.f332497v;
    }

    @Override // x1.b
    public long a() {
        return i3.r.b(this.f332421c.f316014f);
    }

    @Override // x1.b
    public i3.f getDensity() {
        return this.f332419a;
    }

    @Override // x1.b
    public i3.s getLayoutDirection() {
        return this.f332420b.f332453d.f332354h.f332499x;
    }
}
