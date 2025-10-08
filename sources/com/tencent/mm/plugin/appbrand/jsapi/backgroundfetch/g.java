package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 641;
    public static final String NAME = "setBackgroundFetchToken";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        if (jSONObject == null) {
            m2.e("MicroMsg.AppBrand.JsApiSetBackgroundFetchToken", "fail:data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, u(str2, jSONObject2));
            return;
        }
        String strOptString = jSONObject.optString("token");
        if (strOptString.length() <= 1024) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel(lVar.getAppId(), strOptString), f.class, new d(this, lVar, i16));
            return;
        }
        m2.e("MicroMsg.AppBrand.JsApiSetBackgroundFetchToken", "fail:token is too long", null);
        str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        str2 = str != null ? str : "";
        String str4 = z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 101);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i16, u(str2, jSONObject3));
    }
}
