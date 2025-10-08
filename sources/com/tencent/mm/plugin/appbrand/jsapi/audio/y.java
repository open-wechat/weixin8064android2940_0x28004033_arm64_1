package com.tencent.mm.plugin.appbrand.jsapi.audio;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 291;
    public static final String NAME = "createAudioInstanceAsync";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        B(lVar, jSONObject, i16, lVar.getJsRuntime());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCreateAudioInstanceAsync", "hy: create audio instance async invoke", null);
        System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCreateAudioInstanceAsync", "hy: start create audio instance async", null);
        String strB = x.B(lVar);
        HashMap map = new HashMap();
        map.put("audioId", strB);
        d.INSTANCE.a(lVar.getAppId()).f19486a.put(strB, c0Var);
        lVar.a(i16, r("ok", map));
    }
}
