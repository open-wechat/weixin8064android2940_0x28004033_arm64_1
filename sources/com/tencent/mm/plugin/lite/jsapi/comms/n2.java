package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n2 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiGetUserInfo", "Invoke getUserInfo", null);
        com.tencent.mm.storage.d3 d3VarH = nt0.w1.h();
        String strS0 = d3VarH.S0();
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        String strD = com.tencent.mm.modelavatar.b1.ma().q0(d3VarH.h1()).d();
        HashMap map = new HashMap();
        map.put("nickName", strS0);
        map.put("headImg", strD);
        this.f134946e.e(map);
    }
}
