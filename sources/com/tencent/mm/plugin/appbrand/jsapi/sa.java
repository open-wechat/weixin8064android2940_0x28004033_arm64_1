package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes4.dex */
public final class sa implements com.tencent.mm.plugin.appbrand.service.j5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f78018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f78019b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f78020c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f78021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f78022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ua f78023f;

    public sa(String str, String str2, int i16, l lVar, int i17, ua uaVar) {
        this.f78018a = str;
        this.f78019b = str2;
        this.f78020c = i16;
        this.f78021d = lVar;
        this.f78022e = i17;
        this.f78023f = uaVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.j5
    public final void a(com.tencent.mm.plugin.appbrand.service.l5 l5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiPredownloadMiniProgramPackage", "preDownload appId:" + this.f78018a + " moduleName:" + this.f78019b + " scene:" + this.f78020c + " result:" + l5Var, null);
        com.tencent.mm.plugin.appbrand.service.l5 l5Var2 = com.tencent.mm.plugin.appbrand.service.l5.Success_AllPkgDownloaded;
        ua uaVar = this.f78023f;
        int i16 = this.f78022e;
        l lVar = this.f78021d;
        if (l5Var == l5Var2 || l5Var == com.tencent.mm.plugin.appbrand.service.l5.Success_AllPkgDownloadedPrevious || l5Var == com.tencent.mm.plugin.appbrand.service.l5.Success_NoNeedGetCode) {
            lVar.a(i16, uaVar.o("ok"));
        } else {
            lVar.a(i16, uaVar.o("fail"));
        }
    }
}
