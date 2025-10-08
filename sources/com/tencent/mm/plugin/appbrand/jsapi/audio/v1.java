package com.tencent.mm.plugin.appbrand.jsapi.audio;

import com.tencent.mm.autogen.events.ExtPlayerEvent;

/* loaded from: classes9.dex */
public class v1 implements Runnable {
    public v1(JsApiPausePlayVoice$PausePlayVoice jsApiPausePlayVoice$PausePlayVoice) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ExtPlayerEvent extPlayerEvent = new ExtPlayerEvent();
        extPlayerEvent.f51552g.f213746a = 4;
        extPlayerEvent.e();
    }
}
