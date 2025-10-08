package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 293;
    public static final String NAME = "getAudioState";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiGetAudioState", "getAudioState data is null", null);
            lVar.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("audioId");
        if (TextUtils.isEmpty(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiGetAudioState", "getAudioState audioId is empty", null);
            lVar.a(i16, o("fail:audioId is empty"));
        } else {
            b0 b0Var = new b0(this, lVar, i16);
            lVar.getAppId();
            b0Var.f74693g = strOptString;
            b0Var.c();
        }
    }
}
