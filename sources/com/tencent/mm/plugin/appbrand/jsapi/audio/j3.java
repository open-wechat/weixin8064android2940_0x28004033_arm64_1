package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j3 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 32;
    public static final String NAME = "stopRecord";

    public static void C(t8 t8Var) {
        if (x8.K0(b3.f74706m)) {
            return;
        }
        cb1.w0 w0Var = i6.b(t8Var.getAppId()).f73907c;
        if (w0Var != null) {
            w0Var.dismiss();
        }
        new JsApiStopRecordVoice$StopRecordVoice().d();
        b3.f74706m = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        C(t8Var);
        t8Var.a(i16, o("ok"));
    }
}
