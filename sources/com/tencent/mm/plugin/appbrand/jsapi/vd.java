package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class vd extends f {
    public static final int CTRL_INDEX = 1487;
    public static final String NAME = "startWebSearch";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        new JsApiStartWebSearch$StartWebSearchTask(jSONObject).d();
        if (lVar != null) {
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
            lVar.a(i16, u(str, jSONObject2));
        }
    }
}
