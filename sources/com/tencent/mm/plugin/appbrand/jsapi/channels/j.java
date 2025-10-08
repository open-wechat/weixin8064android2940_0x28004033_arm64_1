package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1095;
    public static final String NAME = "ecdsaSign";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiEcdSaSign", "invoke, env is null", null);
            return;
        }
        if (lVar.getContext() == null) {
            m2.s("MicroMsg.AppBrand.JsApiEcdSaSign", "invoke, context is null", null);
            String str2 = TextUtils.isEmpty("fail:internal error invalid android context") ? "fail:internal error" : "fail:internal error invalid android context";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        if (jSONObject == null || x8.K0(jSONObject.optString("signText"))) {
            m2.s("MicroMsg.AppBrand.JsApiEcdSaSign", "invoke, data is null", null);
            str = TextUtils.isEmpty("fail:invalid data") ? "fail:jsapi invalid request data" : "fail:invalid data";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar.a(i16, u(str, jSONObject3));
            return;
        }
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject.put("appId", lVar.getAppId());
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            df0.a.b(new JsApiEcdSaSign$SignRequest(string), h.f75708d, new i(lVar, i16, this));
        } catch (Exception e18) {
            m2.n("MicroMsg.AppBrand.JsApiEcdSaSign", e18, "add appId to Json failed!", new Object[0]);
            str = TextUtils.isEmpty("fail:invalid data") ? "fail:jsapi invalid request data" : "fail:invalid data";
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("errno", 101);
            } catch (Exception e19) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
            }
            lVar.a(i16, u(str, jSONObject4));
        }
    }
}
