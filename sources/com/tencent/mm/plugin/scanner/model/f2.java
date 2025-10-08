package com.tencent.mm.plugin.scanner.model;

/* loaded from: classes13.dex */
public final class f2 implements com.tencent.mm.plugin.scanner.view.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f149531a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xn3.z f149532b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g2 f149533c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f149534d;

    public f2(y yVar, xn3.z zVar, g2 g2Var, c2 c2Var) {
        this.f149531a = yVar;
        this.f149532b = zVar;
        this.f149533c = g2Var;
        this.f149534d = c2Var;
    }

    @Override // com.tencent.mm.plugin.scanner.view.w0
    public void b(boolean z16) {
        rd5.u0 u0Var = rd5.t0.f344539d;
        e2 e2Var = new e2(this.f149531a, this.f149532b, this.f149533c, this.f149534d);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(e2Var, 200L, false);
    }

    @Override // com.tencent.mm.plugin.scanner.view.w0
    public void c() {
    }
}
