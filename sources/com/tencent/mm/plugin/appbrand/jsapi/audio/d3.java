package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.autogen.events.ExtPlayerEvent;

/* loaded from: classes9.dex */
public class d3 implements Runnable {
    public d3(JsApiStopPlayVoice$StopPlayVoice jsApiStopPlayVoice$StopPlayVoice) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtPlayerEvent extPlayerEvent = new ExtPlayerEvent();
        extPlayerEvent.f51552g.f213746a = 2;
        extPlayerEvent.e();
    }
}
