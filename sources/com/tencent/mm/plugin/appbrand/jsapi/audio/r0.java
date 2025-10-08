package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class r0 extends com.tencent.mm.plugin.appbrand.v0 {

    /* renamed from: d */
    public final /* synthetic */ nt0.i2 f74810d;

    /* renamed from: e */
    public final /* synthetic */ String f74811e;

    /* renamed from: f */
    public final /* synthetic */ s0 f74812f;

    public r0(s0 s0Var, nt0.i2 i2Var, String str) {
        this.f74812f = s0Var;
        this.f74810d = i2Var;
        this.f74811e = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() throws JSONException {
        String strF = this.f74810d.f("appId", "");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "onDestroy, appId:%s", strF);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("operationType", "stop");
        } catch (JSONException unused) {
        }
        s0 s0Var = this.f74812f;
        JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask = s0Var.f74803g;
        JsApiOperateBackgroundAudio$OperateBackgroundAudioTask jsApiOperateBackgroundAudio$OperateBackgroundAudioTask = new JsApiOperateBackgroundAudio$OperateBackgroundAudioTask(s0Var, jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74602g, jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74603h);
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.f74574m = jSONObject.toString();
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.f74573i = strF;
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.e();
        JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2 = s0Var.f74803g;
        if (jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2 != null) {
            jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask2.r();
        }
        nt0.i2 i2VarE = nt0.k2.d().e(this.f74811e);
        if (i2VarE != null) {
            i2VarE.h();
        }
    }
}
