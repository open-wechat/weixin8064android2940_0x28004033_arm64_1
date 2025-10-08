package com.tencent.mm.plugin.webview.luggage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class m0 extends zc.e {

    /* renamed from: a */
    public final /* synthetic */ n0 f172523a;

    public m0(n0 n0Var) {
        this.f172523a = n0Var;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("height", this.f172523a.f172545d);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onGetKeyboardHeight";
    }
}
