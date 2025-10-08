package kk5;

/* loaded from: classes14.dex */
public final class g0 extends e0 implements a3 {

    /* renamed from: g, reason: collision with root package name */
    public final e0 f291154g;

    /* renamed from: h, reason: collision with root package name */
    public final o0 f291155h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(e0 origin, o0 enhancement) {
        super(origin.f291144e, origin.f291145f);
        kotlin.jvm.internal.o.g(origin, "origin");
        kotlin.jvm.internal.o.g(enhancement, "enhancement");
        this.f291154g = origin;
        this.f291155h = enhancement;
    }

    @Override // kk5.c3
    public c3 A0(boolean z16) {
        return b3.c(this.f291154g.A0(z16), this.f291155h.z0().A0(z16));
    }

    @Override // kk5.c3
    /* renamed from: B0 */
    public c3 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new g0((e0) kotlinTypeRefiner.a(this.f291154g), kotlinTypeRefiner.a(this.f291155h));
    }

    @Override // kk5.c3
    public c3 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return b3.c(this.f291154g.C0(newAttributes), this.f291155h);
    }

    @Override // kk5.e0
    public z0 D0() {
        return this.f291154g.D0();
    }

    @Override // kk5.e0
    public String E0(vj5.s renderer, vj5.c0 options) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        kotlin.jvm.internal.o.g(options, "options");
        return options.a() ? renderer.v(this.f291155h) : this.f291154g.E0(renderer, options);
    }

    @Override // kk5.a3
    public c3 N() {
        return this.f291154g;
    }

    @Override // kk5.a3
    public o0 i0() {
        return this.f291155h;
    }

    @Override // kk5.e0
    public String toString() {
        return "[@EnhancedForWarnings(" + this.f291155h + ")] " + this.f291154g;
    }

    @Override // kk5.o0
    public o0 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new g0((e0) kotlinTypeRefiner.a(this.f291154g), kotlinTypeRefiner.a(this.f291155h));
    }
}
