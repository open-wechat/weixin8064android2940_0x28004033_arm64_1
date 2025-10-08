package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class ca implements com.tencent.mm.plugin.appbrand.jsapi.w {

    /* renamed from: d */
    public final /* synthetic */ da f72618d;

    public ca(da daVar) {
        this.f72618d = daVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.w
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmbedHalfScreenWxaManager", "page view destroyed, don't resume embed wxa for this page view  [" + hashCode() + ']', null);
        da daVar = this.f72618d;
        daVar.f73147b = "";
        daVar.f73148c = 0;
        daVar.f73149d.set(false);
    }
}
