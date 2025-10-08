package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        boolean zC = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.c();
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetBindPhoneState", "hasBind:" + zC, null);
        HashMap map = new HashMap();
        map.put("bind", Boolean.valueOf(zC));
        this.f134946e.e(map);
    }
}
