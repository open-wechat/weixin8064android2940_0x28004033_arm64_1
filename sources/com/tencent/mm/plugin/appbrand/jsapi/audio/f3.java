package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.t8;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f3 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 35;
    public static final String NAME = "stopVoice";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiStopPlayVoice", "doStopVoice, appId : %s, localId : %s", t8Var.getAppId(), jSONObject.optString(d4.COL_LOCALID));
        new JsApiStopPlayVoice$StopPlayVoice().d();
        t8Var.a(i16, o("ok"));
        t2.f74821h = null;
    }
}
