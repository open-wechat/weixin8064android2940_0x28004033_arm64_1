package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class va implements com.tencent.mm.plugin.finder.view.ho {

    /* renamed from: d */
    public final /* synthetic */ di5.l f128085d;

    /* renamed from: e */
    public final /* synthetic */ xa f128086e;

    /* renamed from: f */
    public final /* synthetic */ int f128087f;

    /* renamed from: g */
    public final /* synthetic */ w65.d f128088g;

    public va(di5.l lVar, xa xaVar, int i16, w65.d dVar) {
        this.f128085d = lVar;
        this.f128086e = xaVar;
        this.f128087f = i16;
        this.f128088g = dVar;
    }

    @Override // w65.d
    public void a(float f16) {
        w65.d dVar = this.f128088g;
        if (dVar != null) {
            dVar.a(f16);
        }
    }

    @Override // w65.d
    public void b() {
        di5.l lVar = this.f128085d;
        if (lVar != null) {
            lVar.invoke(this);
        }
        w65.d dVar = this.f128088g;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        if (!z17) {
            int i17 = this.f128087f;
            xa xaVar = this.f128086e;
            if (z16) {
                di5.l lVar = this.f128085d;
                if (lVar != null) {
                    lVar.invoke(this);
                }
                Integer num = (Integer) xaVar.f128279d.peek();
                if (num == null || num.intValue() != i17) {
                    xaVar.f128279d.push(Integer.valueOf(i17));
                }
            } else {
                Integer num2 = (Integer) xaVar.f128279d.peek();
                if (num2 != null && num2.intValue() == i17) {
                    xaVar.f128279d.pop();
                }
            }
        }
        w65.d dVar = this.f128088g;
        if (dVar != null) {
            dVar.c(z16, z17, i16);
        }
    }

    @Override // w65.d
    public void d() {
        w65.d dVar = this.f128088g;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void e() {
        w65.d dVar = this.f128088g;
        uz2.k0 k0Var = dVar instanceof uz2.k0 ? (uz2.k0) dVar : null;
        if (k0Var != null) {
            k0Var.e();
        }
    }

    @Override // w65.d
    public void f() {
        w65.d dVar = this.f128088g;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void i() {
        w65.d dVar = this.f128088g;
        uz2.k0 k0Var = dVar instanceof uz2.k0 ? (uz2.k0) dVar : null;
        if (k0Var != null) {
            k0Var.i();
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void j() {
        w65.d dVar = this.f128088g;
        uz2.k0 k0Var = dVar instanceof uz2.k0 ? (uz2.k0) dVar : null;
        if (k0Var != null) {
            k0Var.j();
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.ho
    public void m() {
        w65.d dVar = this.f128088g;
        uz2.k0 k0Var = dVar instanceof uz2.k0 ? (uz2.k0) dVar : null;
        if (k0Var != null) {
            k0Var.m();
        }
    }
}
