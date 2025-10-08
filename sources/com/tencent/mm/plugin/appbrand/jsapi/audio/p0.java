package com.tencent.mm.plugin.appbrand.jsapi.audio;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 161;
    public static final String NAME = "operateBackgroundAudio";

    /* renamed from: g */
    public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask f74803g;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (jSONObject == null) {
            lVar.a(i16, o("fail:data is null"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Music.JsApiOperateBackgroundAudio", "operateBackgroundAudio data is null", null);
            return;
        }
        String appId = lVar.getAppId();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Music.JsApiOperateBackgroundAudio", "operateBackgroundAudio appId:%s", appId);
        if (this.f74803g == null) {
            this.f74803g = C(this, lVar, i16);
        }
        JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask = this.f74803g;
        jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74603h = i16;
        jsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask.f74607o = appId;
        D(lVar);
        JsApiOperateBackgroundAudio$OperateBackgroundAudioTask jsApiOperateBackgroundAudio$OperateBackgroundAudioTask = new JsApiOperateBackgroundAudio$OperateBackgroundAudioTask(this, lVar, i16);
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.f74572h = i16;
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.f74573i = appId;
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.f74574m = jSONObject.toString();
        jsApiOperateBackgroundAudio$OperateBackgroundAudioTask.d();
    }

    public JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask C(com.tencent.mm.plugin.appbrand.jsapi.f fVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        return new JsApiSetBackgroundAudioState$SetBackgroundAudioListenerTask(this, lVar, i16);
    }

    public void D(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
    }
}
