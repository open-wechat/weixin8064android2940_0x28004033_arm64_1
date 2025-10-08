package y62;

/* loaded from: classes3.dex */
public final class j0 implements i62.f {

    /* renamed from: a */
    public final /* synthetic */ k0 f430947a;

    /* renamed from: b */
    public final /* synthetic */ int f430948b;

    /* renamed from: c */
    public final /* synthetic */ us4.n f430949c;

    public j0(k0 k0Var, int i16, us4.n nVar) {
        this.f430947a = k0Var;
        this.f430948b = i16;
        this.f430949c = nVar;
    }

    @Override // i62.f
    public void b(int i16, long j16) {
        k0 k0Var = this.f430947a;
        ((zd2.v0) k0Var.business(zd2.v0.class)).n5(this.f430948b);
        ((zd2.v0) k0Var.business(zd2.v0.class)).F3();
        this.f430949c.a(Boolean.TRUE);
    }

    @Override // i62.f
    public void d(int i16, int i17, String str, int i18) {
        this.f430949c.a(Boolean.FALSE);
    }
}
