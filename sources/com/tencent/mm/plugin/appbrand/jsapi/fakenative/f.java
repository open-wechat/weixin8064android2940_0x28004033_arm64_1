package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 593;
    public static final String NAME = "navigateBackH5";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        String str = i6.b(c0Var.getRuntime().f70470m).f73913i;
        m2.j("MicroMsg.JsApiNavigateBackH5", "navigate back H5, businessType:%s", str);
        if (x8.K0(str)) {
            HashMap map = new HashMap();
            map.put("errCode", -1);
            m2.j("MicroMsg.JsApiNavigateBackH5", "fail system error", null);
            c0Var.a(i16, r("fail system error", map));
            return;
        }
        z.e(str, jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA), 0);
        i6.a(c0Var.getAppId()).f73915k = true;
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        c0Var.a(i16, r("ok", map2));
        c0Var.getRuntime().O();
    }
}
