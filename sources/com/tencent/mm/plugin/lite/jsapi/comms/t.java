package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Intent;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class t extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        Intent intent = new Intent();
        JSONObject jSONObjectOptJSONObject = jSONObject.has(WxaLiteAppInfo.KEY_EXTRA_DATA) ? jSONObject.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA) : null;
        if (jSONObjectOptJSONObject != null) {
            intent.putExtra(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObjectOptJSONObject.toString());
        }
        if (jSONObject.optBoolean("onlySetData")) {
            intent.putExtra("onlySetData", true);
        }
        intent.putExtra("animated", jSONObject.optBoolean("animated", true));
        LiteAppCenter.closeWindow(this.f134946e.f335423a, intent);
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
