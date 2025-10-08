package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class vb extends f {
    private static final int CTRL_INDEX = 1087;
    private static final String NAME = "requestSnsPayment";

    /* renamed from: g, reason: collision with root package name */
    public final int f78601g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        c0 c0Var = (c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        Activity activityU = c0Var.getRuntime().U();
        if (activityU == null) {
            String str = TextUtils.isEmpty("fail:internal error invalid android context") ? "fail:internal error" : "fail:internal error invalid android context";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestSnsPayment", "context null", null);
            return;
        }
        ue.h.a(activityU).f(new ub(this, c0Var, i16));
        Bundle bundle = new Bundle();
        bundle.putString("appId", c0Var.getAppId());
        bundle.putInt("payScene", jSONObject.optInt("payScene", 2));
        bundle.putString("timeStamp", jSONObject.optString("timeStamp"));
        bundle.putString("package", jSONObject.optString("package"));
        bundle.putString("nonceStr", jSONObject.optString("nonceStr"));
        bundle.putString("paySign", jSONObject.optString("paySign"));
        bundle.putString("signType", jSONObject.optString("signType"));
        bundle.putString("prepayId", jSONObject.optString("prepayId"));
        bundle.putString("partnerId", jSONObject.optString("partnerId"));
        bundle.putString("bindSerial", jSONObject.optString("bindSerial"));
        bundle.putString("bankType", jSONObject.optString("bankType"));
        bundle.putString("jsapiName", NAME);
        bundle.putString("paymentDeskModalTitle", jSONObject.optString("paymentDeskModalTitle"));
        bundle.putInt("jsapi_type", 1);
        oq4.l.n(activityU, "wallet", ".ui.WXPayJsApiKindaEntranceUI", new Intent().putExtras(bundle), this.f78601g);
    }
}
