package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r1 extends s5 {
    @Override // zc.c
    public String b() {
        return "imagePreview";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            bVar.c("invalid_params", null);
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiImagePreview", "fail, urls is null", null);
            bVar.c("invalid_url", null);
        } else {
            HashMap map = new HashMap();
            map.put("current", jSONObject.optString("thumbUrl"));
            com.tencent.mm.plugin.webview.modeltools.x0.c(map, ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f172146p, new o1(this, bVar, jSONObject));
        }
    }
}
