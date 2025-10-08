package com.tencent.mm.plugin.appbrand.jsapi.storage;

import h21.o0;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78484d;

    /* renamed from: e */
    public final /* synthetic */ int f78485e;

    public g(h hVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f78484d = lVar;
        this.f78485e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f78484d;
        o0 o0Var = (o0) lVar.b(o0.class);
        ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(lVar.getAppId(), o0Var.f258278s, o0Var.f258280u).b(this.f78485e, lVar.getAppId());
    }
}
