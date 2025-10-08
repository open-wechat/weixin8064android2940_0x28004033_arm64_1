package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Map;

/* loaded from: classes6.dex */
public class c9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f71100d;

    public c9(j9 j9Var, String str) {
        this.f71100d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        h9 h9Var;
        if (com.tencent.mm.plugin.appbrand.app.h9.ga() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "parseAndDownload, but storage not ready", null);
            return;
        }
        String str = this.f71100d;
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "sysmsg", null);
        if (mapC == null || mapC.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "parseImpl, parse failed", null);
            return;
        }
        String str2 = (String) mapC.get(".sysmsg.$type");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "parseImpl, type = %s", str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || (h9Var = (h9) j9.f71218d.get(str2)) == null) {
            return;
        }
        h9Var.b(str, mapC);
    }
}
