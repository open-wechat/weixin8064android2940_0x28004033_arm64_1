package com.tencent.mm.plugin.game.luggage.jsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class q0 implements ec0.f {

    /* renamed from: a */
    public final /* synthetic */ r0 f131319a;

    public q0(r0 r0Var) {
        this.f131319a = r0Var;
    }

    @Override // ec0.f
    public void a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("wepkg_info", jSONObject);
        } catch (JSONException unused) {
        }
        this.f131319a.f131323d.a(null, jSONObject2);
    }
}
