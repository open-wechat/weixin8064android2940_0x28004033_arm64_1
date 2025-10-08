package com.tencent.mm.plugin.appbrand.jsapi.audio;

/* loaded from: classes13.dex */
public class p2 implements com.tencent.mm.modelbase.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f74804d;

    public p2(r2 r2Var) {
        this.f74804d = r2Var;
    }

    @Override // com.tencent.mm.modelbase.x0
    public void onCompletion() {
        JsApiStartPlayVoice$StartPlayVoice jsApiStartPlayVoice$StartPlayVoice = this.f74804d.f74814d;
        jsApiStartPlayVoice$StartPlayVoice.f74657n = false;
        jsApiStartPlayVoice$StartPlayVoice.c();
    }
}
