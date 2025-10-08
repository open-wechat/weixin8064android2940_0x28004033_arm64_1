package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 701;
    public static final String NAME = "openSelectPayment";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        Activity activityP0 = c0Var.p0();
        if (activityP0 == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        HashMap map = new HashMap();
        try {
            String appId = c0Var.getAppId();
            String strOptString = jSONObject.optString("sessionid");
            String strOptString2 = jSONObject.optString("url");
            if (strOptString != null && appId != null && !strOptString.isEmpty() && !appId.isEmpty()) {
                map.put("appId", appId);
                map.put("sessionId", strOptString);
                map.put("JSAPIFunc", k());
                if (strOptString2 != null) {
                    map.put("webViewUrl", strOptString2);
                }
                AppBrandJsApiPayService.INSTANCE.startPayComponent(activityP0, c0Var.I0().H1(), "selectPayment", map, new f0(this, c0Var, i16));
                return;
            }
            c0Var.a(i16, r("fail", new d0(this)));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenSelectPayment", e16.getMessage(), null);
            c0Var.a(i16, r("fail", new e0(this)));
        }
    }
}
