package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class s1 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ nt0.i2 f74815d;

    /* renamed from: e */
    public final /* synthetic */ t1 f74816e;

    /* renamed from: f */
    public final /* synthetic */ String f74817f;

    public s1(nt0.i2 i2Var, t1 t1Var, String str) {
        this.f74815d = i2Var;
        this.f74816e = t1Var;
        this.f74817f = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() throws JSONException {
        String strF = this.f74815d.f("appId", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateTingAudio", "onDestroy, appId:" + strF, null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "stop");
        } catch (JSONException unused) {
        }
        t1 t1Var = this.f74816e;
        JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask = t1Var.f74820g;
        kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask);
        com.tencent.mm.plugin.appbrand.jsapi.l service = jsApiSetTingAudioState$SetTingAudioListenerTask.getService();
        JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask2 = t1Var.f74820g;
        kotlin.jvm.internal.o.d(jsApiSetTingAudioState$SetTingAudioListenerTask2);
        JsApiOperateTingAudio$OperateTingAudioTask jsApiOperateTingAudio$OperateTingAudioTask = new JsApiOperateTingAudio$OperateTingAudioTask(t1Var, service, jsApiSetTingAudioState$SetTingAudioListenerTask2.getCallbackId());
        jsApiOperateTingAudio$OperateTingAudioTask.G(jSONObject.toString());
        jsApiOperateTingAudio$OperateTingAudioTask.D(strF);
        jsApiOperateTingAudio$OperateTingAudioTask.e();
        JsApiSetTingAudioState$SetTingAudioListenerTask jsApiSetTingAudioState$SetTingAudioListenerTask3 = t1Var.f74820g;
        if (jsApiSetTingAudioState$SetTingAudioListenerTask3 != null) {
            jsApiSetTingAudioState$SetTingAudioListenerTask3.r();
        }
        nt0.i2 i2VarE = nt0.k2.d().e(this.f74817f);
        if (i2VarE != null) {
            i2VarE.h();
        }
    }
}
