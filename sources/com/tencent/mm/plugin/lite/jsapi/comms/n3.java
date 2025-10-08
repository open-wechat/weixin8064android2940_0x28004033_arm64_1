package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class n3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("PauseDownloadChatFile", "invoke pauseDownloadChatFile.", null);
        String strOptString = jSONObject.optString("messageSvrId");
        String strOptString2 = jSONObject.optString("chatName");
        String strOptString3 = jSONObject.optString("extInfo");
        if (strOptString.isEmpty() || strOptString2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("PauseDownloadChatFile", "invalid param %s", jSONObject.toString());
            this.f134946e.b("invalid param");
        } else {
            h00.f fVar = new h00.f(strOptString2, Long.parseLong(strOptString));
            fVar.f257213e = new h00.a(strOptString3);
            fVar.f257212d = new m3(this);
            ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Ca(fVar);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
