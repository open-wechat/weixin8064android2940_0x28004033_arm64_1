package kk5;

/* loaded from: classes14.dex */
public final class f0 extends e0 implements s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(z0 lowerBound, z0 upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.o.g(lowerBound, "lowerBound");
        kotlin.jvm.internal.o.g(upperBound, "upperBound");
    }

    @Override // kk5.c3
    public c3 A0(boolean z16) {
        return r0.a(this.f291144e.A0(z16), this.f291145f.A0(z16));
    }

    @Override // kk5.c3
    /* renamed from: B0 */
    public c3 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new f0((z0) kotlinTypeRefiner.a(this.f291144e), (z0) kotlinTypeRefiner.a(this.f291145f));
    }

    @Override // kk5.c3
    public c3 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return r0.a(this.f291144e.C0(newAttributes), this.f291145f.C0(newAttributes));
    }

    @Override // kk5.e0
    public z0 D0() {
        return this.f291144e;
    }

    @Override // kk5.e0
    public String E0(vj5.s renderer, vj5.c0 options) {
        kotlin.jvm.internal.o.g(renderer, "renderer");
        kotlin.jvm.internal.o.g(options, "options");
        boolean zC = options.c();
        z0 z0Var = this.f291145f;
        z0 z0Var2 = this.f291144e;
        if (!zC) {
            return renderer.s(renderer.v(z0Var2), renderer.v(z0Var), ok5.c.e(this));
        }
        return "(" + renderer.v(z0Var2) + ".." + renderer.v(z0Var) + ')';
    }

    @Override // kk5.s
    public boolean s0() {
        z0 z0Var = this.f291144e;
        return (z0Var.w0().i() instanceof ti5.e2) && kotlin.jvm.internal.o.b(z0Var.w0(), this.f291145f.w0());
    }

    @Override // kk5.e0
    public String toString() {
        return "(" + this.f291144e + ".." + this.f291145f + ')';
    }

    @Override // kk5.s
    public o0 v(o0 replacement) {
        c3 c3VarA;
        kotlin.jvm.internal.o.g(replacement, "replacement");
        c3 c3VarZ0 = replacement.z0();
        if (c3VarZ0 instanceof e0) {
            c3VarA = c3VarZ0;
        } else {
            if (!(c3VarZ0 instanceof z0)) {
                throw new oh5.j();
            }
            z0 z0Var = (z0) c3VarZ0;
            c3VarA = r0.a(z0Var, z0Var.A0(true));
        }
        return b3.b(c3VarA, c3VarZ0);
    }

    @Override // kk5.o0
    public o0 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new f0((z0) kotlinTypeRefiner.a(this.f291144e), (z0) kotlinTypeRefiner.a(this.f291145f));
    }
}
