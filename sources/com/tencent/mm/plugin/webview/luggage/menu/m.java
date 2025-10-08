package com.tencent.mm.plugin.webview.luggage.menu;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class m extends zc.e {
    public m(o oVar) {
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "favorite");
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "menu:share:appmessage";
    }
}
