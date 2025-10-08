package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.page.p5;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class v0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "loadLibFiles";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        JSONArray jSONArrayOptJSONArray;
        p5 p5Var = (p5) lVar;
        if (p5Var == null || (f139120e = p5Var.getF139120e()) == null) {
            return;
        }
        ICommLibReader iCommLibReaderZ = p5Var.z();
        oh5.f0 f0Var = null;
        f0Var = null;
        if (iCommLibReaderZ != null) {
            if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("paths")) != null) {
                je.e.b(jSONArrayOptJSONArray, new u0(jSONArrayOptJSONArray, iCommLibReaderZ, f139120e, p5Var, i16, this));
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                p5Var.a(i16, o("fail:invalid data"));
                return;
            }
            return;
        }
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        p5Var.a(i16, u(str, jSONObject2));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
