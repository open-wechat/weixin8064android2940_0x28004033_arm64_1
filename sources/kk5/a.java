package kk5;

/* loaded from: classes14.dex */
public final class a extends x {

    /* renamed from: e, reason: collision with root package name */
    public final z0 f291110e;

    /* renamed from: f, reason: collision with root package name */
    public final z0 f291111f;

    public a(z0 delegate, z0 abbreviation) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(abbreviation, "abbreviation");
        this.f291110e = delegate;
        this.f291111f = abbreviation;
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return new a(this.f291110e.C0(newAttributes), this.f291111f);
    }

    @Override // kk5.x
    public z0 F0() {
        return this.f291110e;
    }

    @Override // kk5.x
    public x H0(z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        return new a(delegate, this.f291111f);
    }

    @Override // kk5.z0
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public a A0(boolean z16) {
        return new a(this.f291110e.A0(z16), this.f291111f.A0(z16));
    }

    @Override // kk5.x, kk5.o0
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public a y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a((z0) kotlinTypeRefiner.a(this.f291110e), (z0) kotlinTypeRefiner.a(this.f291111f));
    }
}
