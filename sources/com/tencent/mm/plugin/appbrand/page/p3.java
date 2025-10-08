package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class p3 implements h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f81867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w4[] f81868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f81869c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g3 f81870d;

    public p3(g3 g3Var, u2 u2Var, w4[] w4VarArr, long j16) {
        this.f81870d = g3Var;
        this.f81867a = u2Var;
        this.f81868b = w4VarArr;
        this.f81869c = j16;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h2
    public void a(x1 x1Var, String str) throws JSONException {
        qd qdVar = qd.SWITCH_TAB;
        x1Var.u(this.f81869c, qdVar);
        g3 g3Var = this.f81870d;
        u2 u2Var = this.f81867a;
        g3Var.m(qdVar, u2Var, x1Var);
        g3Var.G(u2Var, x1Var, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h2
    public void b(x1 x1Var, String str) throws JSONException {
        g3 g3Var = this.f81870d;
        u2 u2Var = this.f81867a;
        qd qdVar = qd.SWITCH_TAB;
        w4 w4VarH = g3Var.H(u2Var, x1Var, qdVar, str, rd.a(qdVar));
        this.f81868b[0] = w4VarH;
        x1Var.t(this.f81869c, qdVar, w4VarH, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.h2
    public void c(x1 x1Var, String str) {
    }
}
