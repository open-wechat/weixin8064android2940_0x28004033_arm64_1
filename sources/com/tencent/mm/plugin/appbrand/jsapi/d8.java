package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class d8 extends f {
    private static final int CTRL_INDEX = 288;
    public static final String NAME = "navigateBackApplication";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int i17;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        AppBrandLaunchReferrer appBrandLaunchReferrer = ((com.tencent.mm.plugin.appbrand.k6) yVar.getRuntime()).a0().D;
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        String str = com.tencent.mm.plugin.appbrand.i6.b(yVar.getRuntime().f70470m).f73913i;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiNavigateBackApplication", "navigate back Application, businessType:%s", str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.plugin.appbrand.i6.a(yVar.getAppId()).f73917m = true;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strOptString)) {
            if (strOptString2 == null) {
                strOptString2 = "{}";
            }
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiNavigateBackApplication$NavigateBackAppArgs(strOptString, strOptString2, str, 0), c8.class, null);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(appBrandLaunchReferrer.f72895e) || !((i17 = appBrandLaunchReferrer.f72894d) == 4 || i17 == 7)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiNavigateBackApplication", "navigateBackApplication appid %s,launchScene %d", appBrandLaunchReferrer.f72895e, Integer.valueOf(appBrandLaunchReferrer.f72894d));
            yVar.a(i16, o("fail:not from opensdk"));
            return;
        } else {
            String str2 = appBrandLaunchReferrer.f72895e;
            if (strOptString2 == null) {
                strOptString2 = "{}";
            }
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, new JsApiNavigateBackApplication$NavigateBackAppArgs(str2, strOptString2, str, 0), c8.class, null);
        }
        String str3 = TextUtils.isEmpty(null) ? "ok" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        yVar.a(i16, u(str3, jSONObject2));
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        yVar.k(new a8(this, yVar), 1000L);
    }
}
