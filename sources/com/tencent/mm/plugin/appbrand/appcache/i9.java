package com.tencent.mm.plugin.appbrand.appcache;

import java.util.Map;
import wq4.b07;

/* loaded from: classes8.dex */
public final class i9 implements h9 {
    public i9(c9 c9Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.h9
    public void b(String str, Map map) {
        if (map.get(".sysmsg.AppPublicLibraryNotify") == null) {
            return;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.AppPublicLibraryNotify.Version"), 0);
        String str2 = (String) map.get(".sysmsg.AppPublicLibraryNotify.MD5");
        String str3 = (String) map.get(".sysmsg.AppPublicLibraryNotify.URL");
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.AppPublicLibraryNotify.ForceUpdate"), 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || iO <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "handle library notify, invalid params: url = %s, md5 = %s, version = %d", str3, str2, Integer.valueOf(iO));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "handle library notify, version = %d, md5 = %s, url = %s, forceUpdate = %d", Integer.valueOf(iO), str2, str3, Integer.valueOf(iO2));
        b07 b07Var = new b07();
        b07Var.f395220f = iO;
        b07Var.f395219e = str2;
        b07Var.f395218d = str3;
        b07Var.f395223i = 1;
        b07Var.f395222h = iO2;
        q7.b(-1, b07Var, s7.NewXml, null);
    }
}
