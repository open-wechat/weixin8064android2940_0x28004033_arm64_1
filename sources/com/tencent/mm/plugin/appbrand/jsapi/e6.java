package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e6 extends z0 {
    private static final int CTRL_INDEX = 97;
    private static final String NAME = "getPublicLibVersion";

    public Map B(com.tencent.mm.plugin.appbrand.y yVar) {
        HashMap map = new HashMap();
        AppBrandSysConfigLU appBrandSysConfigLU = (AppBrandSysConfigLU) yVar.b(AppBrandSysConfigLU.class);
        map.put("appDebug", Boolean.valueOf(appBrandSysConfigLU.f258277r.f71036d != 0));
        String str = appBrandSysConfigLU.f258277r.f71012md5;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        map.put("appMd5", str);
        map.put("appVersion", Integer.valueOf(appBrandSysConfigLU.f258277r.pkgVersion));
        ICommLibReader iCommLibReaderZ = yVar.z();
        if (iCommLibReaderZ != null) {
            WxaPkgWrappingInfo wxaPkgWrappingInfo = (WxaPkgWrappingInfo) iCommLibReaderZ.getF85410d();
            map.put("libDebug", Boolean.valueOf(wxaPkgWrappingInfo.f71036d != 0));
            String str2 = wxaPkgWrappingInfo.f71012md5;
            map.put("libMd5", str2 != null ? str2 : "");
            map.put("libVersion", Integer.valueOf(wxaPkgWrappingInfo.pkgVersion));
        }
        map.put("system", Platform.ANDROID);
        map.put("systemVersion", Integer.valueOf(Build.VERSION.SDK_INT));
        return map;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(l lVar, JSONObject jSONObject) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        return !yVar.isRunning() ? o("fail js context not running") : r("ok", B(yVar));
    }
}
