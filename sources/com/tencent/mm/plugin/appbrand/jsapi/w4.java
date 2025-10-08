package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w4 extends f {
    public static final int CTRL_INDEX = 1273;
    public static final String NAME = "choosePhoneNumberAreaCode";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePhoneNumberAreaCode", "choosePhoneNumberAreaCode data:%s", jSONObject);
        if (jSONObject == null) {
            if (t8Var != null) {
                str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
                str2 = str != null ? str : "";
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 101);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                t8Var.a(i16, u(str2, jSONObject2));
                return;
            }
            return;
        }
        Context f139119d = t8Var != null ? t8Var.getF139119d() : null;
        if (f139119d != null) {
            Intent intent = new Intent();
            intent.setClassName(f139119d, "com.tencent.mm.ui.tools.CountryCodeUI");
            intent.putExtra("country_name", "");
            intent.putExtra("couttry_code", "");
            ue.e.e(new v4(f139119d, intent, t8Var, i16, this));
            return;
        }
        if (t8Var != null) {
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i16, u(str2, jSONObject3));
        }
    }
}
