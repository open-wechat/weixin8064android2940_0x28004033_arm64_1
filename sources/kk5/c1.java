package kk5;

/* loaded from: classes14.dex */
public final class c1 extends x implements a3 {

    /* renamed from: e, reason: collision with root package name */
    public final z0 f291129e;

    /* renamed from: f, reason: collision with root package name */
    public final o0 f291130f;

    public c1(z0 delegate, o0 enhancement) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(enhancement, "enhancement");
        this.f291129e = delegate;
        this.f291130f = enhancement;
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        c3 c3VarC = b3.c(this.f291129e.A0(z16), this.f291130f.z0().A0(z16));
        kotlin.jvm.internal.o.e(c3VarC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (z0) c3VarC;
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        c3 c3VarC = b3.c(this.f291129e.C0(newAttributes), this.f291130f);
        kotlin.jvm.internal.o.e(c3VarC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (z0) c3VarC;
    }

    @Override // kk5.x
    public z0 F0() {
        return this.f291129e;
    }

    @Override // kk5.x
    public x H0(z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        return new c1(delegate, this.f291130f);
    }

    @Override // kk5.x, kk5.o0
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public c1 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new c1((z0) kotlinTypeRefiner.a(this.f291129e), kotlinTypeRefiner.a(this.f291130f));
    }

    @Override // kk5.a3
    public c3 N() {
        return this.f291129e;
    }

    @Override // kk5.a3
    public o0 i0() {
        return this.f291130f;
    }

    @Override // kk5.z0
    public String toString() {
        return "[@EnhancedForWarnings(" + this.f291130f + ")] " + this.f291129e;
    }
}
