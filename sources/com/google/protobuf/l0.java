package com.google.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes14.dex */
public final class l0 implements bc {

    /* renamed from: a */
    public final k0 f26889a;

    public l0(k0 k0Var) {
        Charset charset = w6.f27264a;
        if (k0Var == null) {
            throw new NullPointerException("output");
        }
        this.f26889a = k0Var;
        k0Var.f26864a = this;
    }

    public void a(int i16, boolean z16) {
        this.f26889a.x(i16, z16);
    }

    public void b(int i16, y yVar) {
        this.f26889a.z(i16, yVar);
    }

    public void c(int i16, double d16) {
        this.f26889a.B(i16, d16);
    }

    public void d(int i16) {
        this.f26889a.Q(i16, 4);
    }

    public void e(int i16, int i17) {
        this.f26889a.C(i16, i17);
    }

    public void f(int i16, long j16) {
        this.f26889a.E(i16, j16);
    }

    public void g(int i16, float f16) {
        this.f26889a.G(i16, f16);
    }

    public void h(int i16, Object obj, q9 q9Var) {
        k0 k0Var = this.f26889a;
        k0Var.Q(i16, 3);
        q9Var.b((o8) obj, k0Var.f26864a);
        k0Var.Q(i16, 4);
    }

    public void i(int i16, int i17) {
        this.f26889a.H(i16, i17);
    }

    public void j(int i16, long j16) {
        this.f26889a.T(i16, j16);
    }

    public void k(int i16, Object obj, q9 q9Var) {
        this.f26889a.K(i16, (o8) obj, q9Var);
    }

    public final void l(int i16, Object obj) {
        boolean z16 = obj instanceof y;
        k0 k0Var = this.f26889a;
        if (z16) {
            k0Var.N(i16, (y) obj);
        } else {
            k0Var.M(i16, (o8) obj);
        }
    }

    public void m(int i16, int i17) {
        this.f26889a.C(i16, i17);
    }

    public void n(int i16, long j16) {
        this.f26889a.E(i16, j16);
    }

    public void o(int i16, int i17) {
        this.f26889a.R(i16, (i17 >> 31) ^ (i17 << 1));
    }

    public void p(int i16, long j16) {
        this.f26889a.T(i16, (j16 >> 63) ^ (j16 << 1));
    }

    public void q(int i16) {
        this.f26889a.Q(i16, 3);
    }

    public void r(int i16, int i17) {
        this.f26889a.R(i16, i17);
    }

    public void s(int i16, long j16) {
        this.f26889a.T(i16, j16);
    }
}
