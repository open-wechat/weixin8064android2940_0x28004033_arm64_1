package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class o6 extends f {

    @Deprecated
    public static final int CTRL_INDEX = 1083;

    @Deprecated
    public static final String NAME = "highlightBottomBanner";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHighlightBottomBanner", "hideLaunchAppBtnForSinglePage", null);
        if (yVar == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.page.h7 h7VarL0 = yVar instanceof com.tencent.mm.plugin.appbrand.service.c0 ? ((com.tencent.mm.plugin.appbrand.service.c0) yVar).l0() : yVar instanceof com.tencent.mm.plugin.appbrand.page.h7 ? (com.tencent.mm.plugin.appbrand.page.h7) yVar : null;
        if (jSONObject == null || h7VarL0 == null || h7VarL0.Q1 == null || h7VarL0.T1() == null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (!jSONObject.has("shouldHighlight")) {
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar.a(i16, u(str2, jSONObject3));
            return;
        }
        ah0.v.V(new n6(h7VarL0, jSONObject, "shouldHighlight"));
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 0);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        yVar.a(i16, u(str2, jSONObject4));
    }
}
