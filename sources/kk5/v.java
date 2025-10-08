package kk5;

/* loaded from: classes14.dex */
public final class v extends x implements s, nk5.e {

    /* renamed from: g */
    public static final u f291218g = new u(null);

    /* renamed from: e */
    public final z0 f291219e;

    /* renamed from: f */
    public final boolean f291220f;

    public v(z0 z0Var, boolean z16) {
        this.f291219e = z0Var;
        this.f291220f = z16;
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        return z16 ? this.f291219e.A0(z16) : this;
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return new v(this.f291219e.C0(newAttributes), this.f291220f);
    }

    @Override // kk5.x
    public z0 F0() {
        return this.f291219e;
    }

    @Override // kk5.x
    public x H0(z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        return new v(delegate, this.f291220f);
    }

    @Override // kk5.s
    public boolean s0() {
        z0 z0Var = this.f291219e;
        z0Var.w0();
        return z0Var.w0().i() instanceof ti5.e2;
    }

    @Override // kk5.z0
    public String toString() {
        return this.f291219e + " & Any";
    }

    @Override // kk5.s
    public o0 v(o0 replacement) {
        kotlin.jvm.internal.o.g(replacement, "replacement");
        return d1.a(replacement.z0(), this.f291220f);
    }

    @Override // kk5.x, kk5.o0
    public boolean x0() {
        return false;
    }
}
