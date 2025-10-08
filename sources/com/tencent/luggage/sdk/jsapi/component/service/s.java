package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f29030d;

    public s(n nVar) {
        this.f29030d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.debugger.h1 h1VarA = com.tencent.mm.plugin.appbrand.debugger.h1.a();
        n nVar = this.f29030d;
        nVar.f28993y = h1VarA.b((x) nVar.F());
        m1 m1Var = nVar.f28994z;
        if (m1Var != null) {
            m1Var.f28985a = nVar.f28993y;
        }
        nVar.v0(nVar.f28993y);
    }
}
