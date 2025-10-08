package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;

/* loaded from: classes8.dex */
public final class m implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ n f75168d;

    public m(n nVar) {
        this.f75168d = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        a aVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthWithTimeoutListener", "timer expired timeout:" + this.f75168d.f75178f + " ms", null);
        n nVar = this.f75168d;
        n0 n0Var = nVar.f75176d;
        oe oeVar = nVar.f75177e;
        n0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.BaseAuthJsApi", "AuthTimeout callback id:%d", Integer.valueOf(oeVar.f77598e));
        n0Var.D(oeVar.f77595b, oeVar.f77598e, "fail:time out", f51.f.f225950e);
        n nVar2 = this.f75168d;
        synchronized (nVar2) {
            nVar2.f75180h = true;
        }
        n nVar3 = this.f75168d;
        synchronized (nVar3) {
            aVar = nVar3.f75179g;
        }
        if (aVar != null) {
            aVar.a();
        }
        this.f75168d.f75181i = null;
        return false;
    }
}
