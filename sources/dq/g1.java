package dq;

/* loaded from: classes10.dex */
public final class g1 extends t0 {

    /* renamed from: d, reason: collision with root package name */
    public t f215335d;

    /* renamed from: e, reason: collision with root package name */
    public d1 f215336e;

    public g1(t groupInfo) {
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        this.f215335d = groupInfo;
        this.f215336e = new d1(this.f215335d, true);
    }

    @Override // dq.t0
    public k0 a() {
        return new d1(this.f215335d, false);
    }

    @Override // dq.t0
    public k0 b() {
        return this.f215336e;
    }

    @Override // dq.t0
    public void f(k0 k0Var) {
        d1 d1Var = (d1) k0Var;
        kotlin.jvm.internal.o.g(d1Var, "<set-?>");
        this.f215336e = d1Var;
    }
}
