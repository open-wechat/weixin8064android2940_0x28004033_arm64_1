package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1368;
    public static final String NAME = "openCardPkgDetailList";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        af0.c.b("MicroMsg.JsApiOpenCardPkgDetailListWC", "start JsApiOpenCardPkgDetailListWC", new Object[0]);
        if (c0Var == null || jSONObject == null) {
            return;
        }
        Activity activityP0 = c0Var.p0();
        kotlin.jvm.internal.o.f(activityP0, "getPageContext(...)");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
        }
        String string = jSONObject.has("pageName") ? jSONObject.getString("pageName") : null;
        if (string == null || string.length() == 0) {
            af0.c.a("MicroMsg.JsApiOpenCardPkgDetailListWC", "pageName is null", new Object[0]);
            String str2 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str, jSONObject2));
            return;
        }
        if (kotlin.jvm.internal.o.b(string, "weixin://mktcard/membercard")) {
            af0.c.b("MicroMsg.JsApiOpenCardPkgDetailListWC", "open membercard list ui", new Object[0]);
            Intent intent = new Intent();
            intent.putExtra("key_membercard_page_is_from_jsapi", true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 9);
            oq4.l.j(activityP0, "card", ".ui.v3.VipCardListUI", intent, null);
            String str4 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str4 != null ? str4 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            c0Var.a(i16, u(str, jSONObject3));
            return;
        }
        if (kotlin.jvm.internal.o.b(string, "weixin://mktcard/cert")) {
            af0.c.b("MicroMsg.JsApiOpenCardPkgDetailListWC", "open cert ticket list ui", new Object[0]);
            Intent intent2 = new Intent();
            intent2.putExtra("key_ticket_page_is_from_jsapi", true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 4, 9);
            oq4.l.j(activityP0, "card", ".ui.v2.CardTicketListUI", intent2, null);
            String str6 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str6 != null ? str6 : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 0);
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            c0Var.a(i16, u(str, jSONObject4));
        }
    }
}
