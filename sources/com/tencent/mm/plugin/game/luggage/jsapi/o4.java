package com.tencent.mm.plugin.game.luggage.jsapi;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o4 extends com.tencent.mm.plugin.webview.luggage.jsapi.s5 {
    @Override // zc.c
    public String b() {
        return "sendMessageToLiteApp";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) throws JSONException {
        Long lValueOf;
        Long lValueOf2;
        JSONObject jSONObject = bVar.f443392b.f380908c;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("target");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendMessageToLiteApp", "target is null", null);
            bVar.c("target is null", null);
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("type");
        long jValueOf = 0L;
        long jValueOf2 = 0L;
        if (strOptString.equals(oa.b.SOURCE)) {
            Context context = ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443406d;
            if (!(context instanceof Activity)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendMessageToLiteApp", "context is not Activity %s", context.getClass().getName());
                bVar.c("context is not Activity", null);
                return;
            } else {
                Activity activity = (Activity) context;
                lValueOf = Long.valueOf(activity.getIntent().getLongExtra("liteAppUuid", 0L));
                lValueOf2 = Long.valueOf(activity.getIntent().getLongExtra("liteAppPageId", 0L));
            }
        } else {
            if (!strOptString.equals("liteapp")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendMessageToLiteApp", "Invalid target type", null);
                bVar.c("Invalid target type", null);
                return;
            }
            String[] strArrSplit = jSONObjectOptJSONObject.optString(gl.d4.COL_ID).split("_");
            if (strArrSplit.length == 2) {
                jValueOf = Long.valueOf(Long.parseLong(strArrSplit[0]));
                jValueOf2 = Long.valueOf(Long.parseLong(strArrSplit[1]));
            }
            lValueOf = jValueOf;
            lValueOf2 = jValueOf2;
        }
        if (lValueOf.longValue() == 0 || lValueOf2.longValue() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSendMessageToLiteApp", "appUuid or pageId error", null);
            bVar.c("appUuid or pageId error", null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("appUuid", lValueOf.longValue());
        bundle.putLong("pageId", lValueOf2.longValue());
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", "gameWebview");
            zc.o0 o0Var = ((com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a).f443451i;
            jSONObject3.put(gl.d4.COL_ID, Integer.toString(o0Var != null ? o0Var.f443435r : 0));
            jSONObject2.put(oa.b.SOURCE, jSONObject3);
            jSONObject2.put("data", jSONObject.optJSONObject("data"));
            bundle.putString("data", jSONObject2.toString());
            com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, n4.class, new m4(this, bVar));
        } catch (JSONException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSendMessageToLiteApp", "json exception", null);
            bVar.c("json exception", null);
        }
    }
}
