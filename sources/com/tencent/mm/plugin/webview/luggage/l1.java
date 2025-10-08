package com.tencent.mm.plugin.webview.luggage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l1 extends zc.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f172520a;

    public l1(e0 e0Var, String str) {
        this.f172520a = str;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", this.f172520a);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "activity:state_change";
    }
}
