package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class nc extends f {
    public static final int CTRL_INDEX = 1349;
    public static final String NAME = "setNeedsAcceptPrivacy";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (t8Var == null) {
            return;
        }
        if (jSONObject == null) {
            return;
        }
        AppBrandRuntime runtime = t8Var.getRuntime();
        runtime.f70489w1 = jSONObject.optJSONArray("needPrivacyJsApis");
        runtime.f70492x1 = jSONObject.optJSONArray("needPrivacyPipes");
        runtime.f70495y1 = jSONObject.optJSONArray("needPrivacyAuths");
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str, jSONObject2));
    }
}
