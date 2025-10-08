package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("url");
        if (x8.K0(strOptString)) {
            this.f134946e.b("url is null");
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new s3(this, strOptString));
    }
}
