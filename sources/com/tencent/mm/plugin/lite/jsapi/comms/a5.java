package com.tencent.mm.plugin.lite.jsapi.comms;

import android.os.Bundle;
import com.tencent.liteapp.storage.LiteAppOpenScene;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.webview.model.SendDataToH5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a5 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        int i16;
        try {
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
            JSONObject jSONObject3 = jSONObject.getJSONObject("target");
            String string = jSONObject3.getString("type");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(oa.b.SOURCE, jSONObject.getJSONObject(oa.b.SOURCE));
            jSONObject4.put("data", jSONObject2);
            Bundle extraData = LiteAppCenter.getUICallback(this.f134946e.f335423a).getExtraData();
            if (string.equals(oa.b.SOURCE)) {
                i16 = extraData.getInt("webviewId", -1);
            } else {
                if (!string.equals("webview") && !string.equals("gameWebview")) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendMessageToSource", "Invalid target type", null);
                    this.f134947f.a("json exception");
                    return;
                }
                String strOptString = jSONObject3.optString(gl.d4.COL_ID);
                i16 = !strOptString.isEmpty() ? Integer.parseInt(strOptString) : -1;
            }
            if (i16 == -1) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendMessageToSource", "Invalid target id", null);
                this.f134947f.a("Invalid target id");
                return;
            }
            SendDataToH5Event sendDataToH5Event = new SendDataToH5Event(i16, "onLiteAppMessage", jSONObject4);
            LiteAppOpenScene liteAppOpenSceneFromInt = LiteAppOpenScene.fromInt(extraData.getInt("openScene", -1));
            if (liteAppOpenSceneFromInt == LiteAppOpenScene.WEBVIEW || string.equals("webview")) {
                SendDataToH5Event.g(sendDataToH5Event);
            } else {
                if (liteAppOpenSceneFromInt != LiteAppOpenScene.GAME && !string.equals("gameWebview")) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendMessageToSource", "Invalid open scene", null);
                    this.f134947f.a("Invalid open scene");
                    return;
                }
                SendDataToH5Event.f(sendDataToH5Event);
            }
            this.f134947f.b();
        } catch (JSONException unused) {
            this.f134947f.a("json exception");
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendMessageToSource", "json exception", null);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
