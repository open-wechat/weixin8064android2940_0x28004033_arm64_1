package com.tencent.mm.plugin.webview.luggage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class v extends zc.e {

    /* renamed from: a */
    public final /* synthetic */ w f172601a;

    public v(w wVar) {
        this.f172601a = wVar;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f172601a.f172609e);
            jSONObject.put("set_cookie", 1);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageGetA8KeyUtil", "onGetA8Key, e:" + e16.getMessage(), null);
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onGetA8KeyUrl";
    }
}
