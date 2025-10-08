package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l2 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ nt0.i2 f74786d;

    /* renamed from: e */
    public final /* synthetic */ m2 f74787e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f74788f;

    /* renamed from: g */
    public final /* synthetic */ int f74789g;

    public l2(nt0.i2 i2Var, m2 m2Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74786d = i2Var;
        this.f74787e = m2Var;
        this.f74788f = lVar;
        this.f74789g = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() throws JSONException {
        String strF = this.f74786d.f("appId", "");
        kotlin.jvm.internal.o.f(strF, "getString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetTingAudioState", "onDestroy, appId:%s", strF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "stop");
        } catch (JSONException unused) {
        }
        JsApiSetTingAudioState$SeTingAudioStateTask jsApiSetTingAudioState$SeTingAudioStateTask = new JsApiSetTingAudioState$SeTingAudioStateTask(this.f74787e, this.f74788f, this.f74789g);
        jsApiSetTingAudioState$SeTingAudioStateTask.N(jSONObject.toString());
        jsApiSetTingAudioState$SeTingAudioStateTask.I(strF);
        jsApiSetTingAudioState$SeTingAudioStateTask.e();
    }
}
