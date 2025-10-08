package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n0 extends s5 implements com.tencent.mm.ipcinvoker.j {

    @ve0.a
    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            try {
                JSONObject jSONObject = new JSONObject(((Bundle) obj).getString("data"));
                mj4.d.a(jSONObject.optString("eventName"), jSONObject.optJSONObject("data"));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("JsApiDispatchEvent", e16, "", new Object[0]);
            }
        }
    }

    @Override // zc.c
    public String b() {
        return "dispatchEvent";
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
        if (jSONObject == null || jSONObject.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("JsApiDispatchEvent", "dispatch liteapp  process data: empty", null);
            bVar.c("fail: dispatch liteapp  process data: empty", null);
            return;
        }
        if (jSONObject.has("liteAppInfo")) {
            com.tencent.mm.sdk.platformtools.m2.j("JsApiDispatchEvent", "dispatch liteapp  process data:%s", jSONObject.toString());
            Bundle bundle = new Bundle();
            bundle.putString("data", jSONObject.toString());
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, getClass(), null);
            bVar.a();
            return;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = z9.f182651c;
        if (x8.R0(context, str)) {
            if (!com.tencent.mm.sdk.platformtools.a3.q() || jSONObject.optLong("liteCallbackId", 0L) == 0) {
                mj4.d.a(jSONObject.optString("eventName"), jSONObject.optJSONObject("data"));
                bVar.a();
            } else {
                Bundle bundle2 = new Bundle();
                bundle2.putString("data", jSONObject.toString());
                com.tencent.mm.ipcinvoker.d0.d(str, bundle2, a.class, null);
                bVar.a();
            }
        }
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        try {
            JSONObject jSONObject = new JSONObject(bundle.getString("data"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("liteAppInfo");
            String strOptString = jSONObject.optString("eventName");
            if (jSONObjectOptJSONObject != null && ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).qc()) {
                LiteAppCenter.dispatchStore(jSONObjectOptJSONObject.optString("appId"), strOptString, (Object) bundle.getString("data"));
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("JsApiDispatchEvent", e16, "", new Object[0]);
        }
    }
}
