package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m8 extends f {
    public static final int CTRL_INDEX = 925;
    public static final String NAME = "requestOfflineUserBindQuery";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOfflineUserBindQuery", "invoke JsApiOfflineUserBindQuery! data is \uff1a%s", jSONObject.toString());
        if (yVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOfflineUserBindQuery", "fail:component is null", null);
        } else {
            if (yVar.getF139119d() != null) {
                AppBrandInitConfig appBrandInitConfigA0 = yVar.getRuntime().a0();
                String str = appBrandInitConfigA0.f72848d;
                String str2 = appBrandInitConfigA0.f72849e;
                String currentUrl = yVar.getRuntime().d0().getCurrentUrl();
                String strOptString = jSONObject.optString("nonceStr");
                String strOptString2 = jSONObject.optString("timeStamp");
                String strOptString3 = jSONObject.optString("paySign");
                String strOptString4 = jSONObject.optString("signType");
                String strOptString5 = jSONObject.optString("package");
                Bundle bundle = new Bundle();
                bundle.putString("appId", str);
                bundle.putString("appName", str2);
                bundle.putString("appPath", currentUrl);
                bundle.putString("nonceStr", strOptString);
                bundle.putString("timeStamp", strOptString2);
                bundle.putString("paySign", strOptString3);
                bundle.putString("signType", strOptString4);
                bundle.putString("packageInfo", strOptString5);
                com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, bundle, l8.class, new j8(this, yVar, i16));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOfflineUserBindQuery", "fail:context is null", null);
            yVar.a(i16, o("fail:context is null"));
        }
    }
}
