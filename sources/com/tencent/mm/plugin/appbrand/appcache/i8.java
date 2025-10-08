package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class i8 extends com.tencent.mm.pluginsdk.res.downloader.model.b0 {
    public i8() {
        super("WxaPkgDownload", new l8());
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.b0
    public int g(com.tencent.mm.pluginsdk.res.downloader.model.u uVar) {
        int iG = super.g(uVar);
        if (iG != 1) {
            return iG;
        }
        f(uVar);
        return 2;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.b0, com.tencent.mm.pluginsdk.res.downloader.model.n
    /* renamed from: h */
    public com.tencent.mm.pluginsdk.res.downloader.model.m e(com.tencent.mm.pluginsdk.res.downloader.model.u uVar) {
        j8 j8Var = new j8((k11.b) uVar);
        j8Var.f179437g = this.f179367d;
        return j8Var;
    }
}
