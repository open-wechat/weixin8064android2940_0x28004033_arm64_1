package com.tencent.mm.plugin.webview.luggage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class g0 extends zc.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f172179a;

    public g0(h0 h0Var, String str) {
        this.f172179a = str;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("smiley", this.f172179a);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return d51.d.NAME;
    }
}
