package com.tencent.mm.plugin.appbrand.debugger;

/* loaded from: classes8.dex */
public class h1 {

    /* renamed from: b, reason: collision with root package name */
    public static volatile h1 f73337b;

    /* renamed from: a, reason: collision with root package name */
    public g1 f73338a;

    public static h1 a() {
        if (f73337b == null) {
            synchronized (h1.class) {
                if (f73337b == null) {
                    f73337b = new h1();
                }
            }
        }
        return f73337b;
    }

    public g1 b(com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        a1 a1Var;
        if (xVar == null || xVar.I0() == null) {
            return null;
        }
        if (xVar.I0().f70496z) {
            g1 g1Var = this.f73338a;
            if (g1Var != null && (a1Var = g1Var.f73325d) != null) {
                a1Var.b(xVar, xVar.I0().a0().F);
                this.f73338a.f73325d.f73197x = xVar.I0().a0().H;
                g1 g1Var2 = this.f73338a;
                g1Var2.R(g1Var2.f73325d, true, true);
                xVar.I0().f70496z = false;
                return this.f73338a;
            }
            xVar.I0().f70496z = false;
        }
        this.f73338a = new g1();
        a1 a1Var2 = new a1();
        a1Var2.b(xVar, xVar.I0().a0().F);
        a1Var2.f73197x = xVar.I0().a0().H;
        this.f73338a.R(a1Var2, false, true);
        return this.f73338a;
    }
}
