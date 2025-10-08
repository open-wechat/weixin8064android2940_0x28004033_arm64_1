package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 290;
    public static final String NAME = "destroyAudioInstance";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        B(lVar, jSONObject, i16, lVar.getJsRuntime());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiDestroyInstanceAudio", "destroyAudioInstance fail, data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiDestroyInstanceAudio", "destroyAudioInstance data:%s", jSONObject.toString());
        String strOptString = jSONObject.optString("audioId");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiDestroyInstanceAudio", "audioId is empty", null);
            lVar.a(i16, o("fail:audioId is empty"));
            return;
        }
        z zVar = new z(this, lVar, i16);
        lVar.getAppId();
        zVar.f74860g = strOptString;
        zVar.c();
        d.INSTANCE.a(lVar.getAppId()).b(strOptString);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }
}
