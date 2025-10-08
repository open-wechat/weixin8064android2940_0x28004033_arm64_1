package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class q3 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f81928a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w4[] f81929b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g3 f81930c;

    public q3(g3 g3Var, u2 u2Var, w4[] w4VarArr) {
        this.f81930c = g3Var;
        this.f81928a = u2Var;
        this.f81929b = w4VarArr;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h2
    public void a(x1 x1Var, String str) {
        this.f81930c.G(this.f81928a, x1Var, qd.SWITCH_TAB);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h2
    public void b(x1 x1Var, String str) {
        g3 g3Var = this.f81930c;
        u2 u2Var = this.f81928a;
        qd qdVar = qd.SWITCH_TAB;
        this.f81929b[0] = g3Var.H(u2Var, x1Var, qdVar, str, rd.a(qdVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h2
    public void c(x1 x1Var, String str) {
    }
}
