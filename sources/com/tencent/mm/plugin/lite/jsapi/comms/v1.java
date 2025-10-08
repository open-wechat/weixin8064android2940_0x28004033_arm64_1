package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("sessionFrom");
        if (strOptString.length() > 1024) {
            strOptString.substring(0, 1024);
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiEnterContact", "enterContact sessionFrom length is large than 1024!", null);
        }
        String strOptString2 = jSONObject.optString("appId");
        String strOptString3 = jSONObject.optString("userName");
        if (x8.K0(strOptString2) || x8.K0(strOptString3)) {
            this.f134947f.a("expected necessary param");
            return;
        }
        jSONObject.optString("businessId");
        jSONObject.optBoolean("showMessageCard", false);
        jSONObject.optString("sendMessageTitle");
        jSONObject.optString("sendMessagePath");
        jSONObject.optString("sendMessageImg");
        jSONObject.optString("headimgUrl");
        jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        jSONObject.optString("subTitle");
        ((com.tencent.mm.plugin.appbrand.app.n2) ((com.tencent.mm.plugin.appbrand.service.e5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.e5.class))).da(com.tencent.mm.sdk.platformtools.a3.f181960a, strOptString3, null, strOptString2, 2, null, new com.tencent.mm.plugin.appbrand.service.d5() { // from class: com.tencent.mm.plugin.lite.jsapi.comms.v1$$a
            @Override // com.tencent.mm.plugin.appbrand.service.d5
            public final void onResult(int i16, String str2) throws JSONException {
                v1 v1Var = this.f135185a;
                v1Var.getClass();
                HashMap map = new HashMap();
                map.put("retCode", Integer.valueOf(i16));
                map.put("errMsg", str2);
                v1Var.f134947f.c(map);
            }
        });
    }
}
