package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class d3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140512d;

    public d3(SightCaptureUI sightCaptureUI) {
        this.f140512d = sightCaptureUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SightCaptureUI sightCaptureUI = this.f140512d;
        if (sightCaptureUI.f140428h != 4) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "checkPreviewStatusRunnable, not previewing now!!!", null);
            sightCaptureUI.Z6(9);
        }
    }
}
