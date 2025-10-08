package com.tencent.mm.plugin.webview.luggage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o0 extends zc.e {
    public o0(p0 p0Var) {
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("height", 0);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onGetKeyboardHeight";
    }
}
