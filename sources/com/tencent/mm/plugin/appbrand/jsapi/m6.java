package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCString;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m6 extends f {
    public static final int CTRL_INDEX = 1159;
    public static final String NAME = "getWeAppNewTipsInfo";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (t8Var == null || t8Var.getF139119d() == null || jSONObject == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWeAppNewTipsInfo", "data:%s", jSONObject.toString());
        String strOptString = jSONObject.optString("pathKey");
        if (strOptString == null) {
            strOptString = "";
        }
        if (wk5.i0.w(strOptString, "weapp_internal_", false)) {
            com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(strOptString), j6.class, new l6(t8Var, i16, this));
            return;
        }
        String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        String str2 = str != null ? str : "";
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str2, jSONObject2));
    }
}
