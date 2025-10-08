package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 707;
    public static final String NAME = "requestVerifyUserIdentity";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestVerifyUserIdentity", "invoke JsApiRequestVerifyUserIdentity!", null);
        if (c0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestVerifyUserIdentity", "fail:component is null", null);
            return;
        }
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestVerifyUserIdentity", "fail:context is null", null);
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        HashMap map = new HashMap();
        try {
            String appId = c0Var.getAppId();
            String strOptString = jSONObject.optString("sessionid");
            if (strOptString == null || appId == null || strOptString.isEmpty() || appId.isEmpty()) {
                c0Var.a(i16, r("fail", new y1(this)));
            } else {
                map.put("appId", appId);
                map.put("sessionId", strOptString);
                AppBrandJsApiPayService.INSTANCE.startPayComponent(activityP0, c0Var.I0().H1(), "verifyUserIdentity", map, new a2(this, c0Var, i16));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestVerifyUserIdentity", e16.getMessage(), null);
            c0Var.a(i16, r("fail", new z1(this)));
        }
    }
}
