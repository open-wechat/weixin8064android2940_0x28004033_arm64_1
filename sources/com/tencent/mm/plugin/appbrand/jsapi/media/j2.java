package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public class j2 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77035d;

    public j2(c3 c3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f77035d = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        if (this.f77035d.getAppId() != null) {
            com.tencent.mm.plugin.appbrand.i6.a(this.f77035d.getAppId()).f73910f = false;
        }
        com.tencent.mm.plugin.appbrand.x0.e(this.f77035d.getAppId(), this);
    }
}
