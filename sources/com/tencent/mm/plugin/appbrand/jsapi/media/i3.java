package com.tencent.mm.plugin.appbrand.jsapi.media;

/* loaded from: classes8.dex */
public class i3 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77015d;

    public i3(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f77015d = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMedia, onResume, remove listener", null);
        x3.f77278h = false;
        com.tencent.mm.plugin.appbrand.x0.e(this.f77015d.getAppId(), this);
    }
}
