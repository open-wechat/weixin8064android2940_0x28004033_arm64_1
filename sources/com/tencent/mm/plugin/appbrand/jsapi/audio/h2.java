package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class h2 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 481;
    public static final String NAME = "setInnerAudioOption";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String appId = lVar.getAppId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetInnerAudioOption", "data:%s, appId:%s", jSONObject, appId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPlayerHelper", "getAudioContextOption()", null);
        dl.f0 f0Var = new dl.f0();
        f0Var.f212764a.f212527a = 20;
        v93.c.a(f0Var);
        yt0.a aVar = f0Var.f212765b.f212669c;
        if (aVar == null) {
            aVar = new yt0.a();
        }
        if (!TextUtils.isEmpty(appId) && !TextUtils.isEmpty(aVar.f439312c) && !appId.equalsIgnoreCase(aVar.f439312c)) {
            aVar.f439310a = true;
            aVar.f439311b = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetInnerAudioOption", "reset AudioContextParam", null);
        }
        aVar.f439312c = appId;
        if (jSONObject.has("mixWithOther")) {
            aVar.f439310a = jSONObject.optBoolean("mixWithOther", true);
        }
        if (jSONObject.has("speakerOn")) {
            aVar.f439311b = jSONObject.optBoolean("speakerOn", true);
        }
        if (!aVar.f439311b) {
            aVar.f439310a = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AudioPlayerHelper", "setAudioContextOption, mixWithOther:%b", Boolean.valueOf(aVar.f439310a));
        dl.f0 f0Var2 = new dl.f0();
        dl.d0 d0Var = f0Var2.f212764a;
        d0Var.f212527a = 19;
        d0Var.f212532f = aVar;
        v93.c.a(f0Var2);
        boolean z16 = f0Var2.f212765b.f212667a;
        lVar.a(i16, o("ok"));
    }
}
