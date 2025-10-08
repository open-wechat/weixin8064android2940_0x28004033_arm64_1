package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    @Override // zc.c
    public String b() {
        return "getWepkgFileInfo";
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWepkgFileInfo", "invokeInOwn", null);
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            bVar.c("invalid_params", null);
            return;
        }
        String strOptString = jSONObject.optString("wepkgId");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("files");
        if (x8.K0(strOptString) || jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            bVar.c("null_data", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetWepkgFileInfo", "wepkgId:[%s] files:[%s]", strOptString, jSONArrayOptJSONArray.toString());
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            try {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                map.put(jSONObject2.optString("rid"), jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_FORMAT));
            } catch (JSONException unused) {
            }
        }
        ((rd5.t0) rd5.t0.f344539d).g(new b1(this, strOptString, map, bVar));
    }
}
