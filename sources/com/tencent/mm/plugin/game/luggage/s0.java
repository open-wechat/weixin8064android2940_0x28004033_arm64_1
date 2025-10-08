package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s0 extends zc.e {

    /* renamed from: a */
    public final /* synthetic */ t0 f131545a;

    public s0(t0 t0Var) {
        this.f131545a = t0Var;
    }

    @Override // zc.e
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.f131545a.f131548e);
            jSONObject.put("set_cookie", 1);
        } catch (Exception e16) {
            m2.e("MicroMsg.LuggageGetA8KeyUtil", "onGetA8Key, e:" + e16.getMessage(), null);
        }
        return jSONObject;
    }

    @Override // zc.e
    public String b() {
        return "onGetA8KeyUrl";
    }
}
