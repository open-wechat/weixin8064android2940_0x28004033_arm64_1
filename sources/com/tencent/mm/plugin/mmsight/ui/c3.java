package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140504d;

    public c3(SightCaptureUI sightCaptureUI) {
        this.f140504d = sightCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SightCaptureUI sightCaptureUI = this.f140504d;
        if (sightCaptureUI.f140428h != 7 || sightCaptureUI.f140434p == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "showRecoderProgressBar", null);
        sightCaptureUI.f140434p.h();
    }
}
