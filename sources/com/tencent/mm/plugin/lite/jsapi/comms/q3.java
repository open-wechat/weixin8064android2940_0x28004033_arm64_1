package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class q3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("targetAppId");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (x8.K0(strOptString)) {
            this.f134947f.a("invalid_targetAppId");
            return;
        }
        ((t51.s) ((yr.b4) bv4.n0.c(yr.b4.class))).da(strOptString, jSONObjectOptJSONObject.toString());
        this.f134947f.b();
    }
}
