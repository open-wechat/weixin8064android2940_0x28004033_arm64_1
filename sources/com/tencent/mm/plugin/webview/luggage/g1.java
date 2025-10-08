package com.tencent.mm.plugin.webview.luggage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g1 extends zc.e {

    /* renamed from: a */
    public final /* synthetic */ boolean f172180a;

    public g1(h1 h1Var, boolean z16) {
        this.f172180a = z16;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isAccessibilityMode", this.f172180a);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onAccessibilityStateChange";
    }
}
