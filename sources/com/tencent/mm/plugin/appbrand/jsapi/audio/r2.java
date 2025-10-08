package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.autogen.events.ExtPlayerEvent;
import dl.o8;

/* loaded from: classes13.dex */
public class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiStartPlayVoice$StartPlayVoice f74814d;

    public r2(JsApiStartPlayVoice$StartPlayVoice jsApiStartPlayVoice$StartPlayVoice) {
        this.f74814d = jsApiStartPlayVoice$StartPlayVoice;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f74814d.f74656m;
        p2 p2Var = new p2(this);
        q2 q2Var = new q2(this);
        ExtPlayerEvent extPlayerEvent = new ExtPlayerEvent();
        o8 o8Var = extPlayerEvent.f51552g;
        o8Var.f213746a = 1;
        o8Var.f213747b = str;
        o8Var.f213748c = true;
        o8Var.f213749d = true;
        o8Var.f213750e = p2Var;
        o8Var.f213751f = q2Var;
        extPlayerEvent.e();
    }
}
