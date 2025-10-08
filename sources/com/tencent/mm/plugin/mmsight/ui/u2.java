package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class u2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140634d;

    public u2(SightCaptureUI sightCaptureUI) {
        this.f140634d = sightCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SightCaptureUI sightCaptureUI = this.f140634d;
        String strI = s63.d.i(sightCaptureUI.f140432n.getFilePath());
        if (x8.K0(strI)) {
            return;
        }
        x3.h(new t2(this, ((strI + "\n" + String.format("FPS: %s", Float.valueOf(sightCaptureUI.f140432n.c()))) + "\n" + String.format("TIME_RECODER_2_PLAY: %s", Long.valueOf(s63.d.n("TIME_RECODER_2_PLAY")))) + "\n" + String.format("CPU: cur %s max:%s", vn.r.d(), vn.r.e())));
    }
}
