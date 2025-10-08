package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
class e2 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nt0.i2 f74721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f74722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74723f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d2 f74724g;

    public e2(d2 d2Var, nt0.i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f74724g = d2Var;
        this.f74721d = i2Var;
        this.f74722e = lVar;
        this.f74723f = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() throws JSONException {
        String strF = this.f74721d.f("appId", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiSetBackgroundAudioState", "onDestroy, appId:%s", strF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "stop");
        } catch (JSONException unused) {
        }
        JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask jsApiSetBackgroundAudioState$SetBackgroundAudioStateTask = new JsApiSetBackgroundAudioState$SetBackgroundAudioStateTask(this.f74724g, this.f74722e, this.f74723f);
        jsApiSetBackgroundAudioState$SetBackgroundAudioStateTask.f74619n = jSONObject.toString();
        jsApiSetBackgroundAudioState$SetBackgroundAudioStateTask.f74617i = strF;
        jsApiSetBackgroundAudioState$SetBackgroundAudioStateTask.e();
    }
}
