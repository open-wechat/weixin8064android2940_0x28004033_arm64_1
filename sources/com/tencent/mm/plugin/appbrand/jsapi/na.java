package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class na extends f {
    public static final int CTRL_INDEX = 430;
    public static final String NAME = "pageNotFoundCallback";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = (com.tencent.luggage.sdk.jsapi.component.service.x) lVar;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPageNotFoundCallback", "data is null, do nothing", null);
            xVar.a(i16, o("fail"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPageNotFoundCallback", "pageNotFoundCallback data:%s", jSONObject);
        boolean zOptBoolean = jSONObject.optBoolean("hasHandler", false);
        int iOptInt = jSONObject.optInt("webviewId", -1);
        com.tencent.mm.plugin.appbrand.page.h7 h7VarL0 = ((com.tencent.mm.plugin.appbrand.service.c0) xVar).l0();
        if (!zOptBoolean) {
            if (h7VarL0 != null && h7VarL0.M0() == iOptInt) {
                h7VarL0.p(new ma(this, h7VarL0));
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPageNotFoundCallback", "currentPageView is null, return", null);
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            xVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (h7VarL0 != null) {
            h7VarL0.R1(true);
            if (h7VarL0.M0() != iOptInt) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPageNotFoundCallback", "appBrandPageView.getCurrentPageId():%d, webviewId:%d, mismatch", Integer.valueOf(h7VarL0.M0()), Integer.valueOf(iOptInt));
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPageNotFoundCallback", "appBrandPageView is null", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPageNotFoundCallback", "already handler, ignore", null);
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        xVar.a(i16, u(str2, jSONObject3));
    }
}
