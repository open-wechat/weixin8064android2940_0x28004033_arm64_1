package com.tencent.mm.plugin.scanner.view;

import com.tencent.mm.plugin.scanner.util.ScanCameraLightDetector;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCardRectView f150602d;

    public p(ScanCardRectView scanCardRectView) {
        this.f150602d = scanCardRectView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScanCameraLightDetector scanCameraLightDetector = ScanCameraLightDetector.f150460l;
        int i16 = ScanCardRectView.f150519z;
        try {
            scanCameraLightDetector.f150462b = ((dn3.a) this.f150602d.f201916e).d(true);
            scanCameraLightDetector.c();
        } catch (Exception e16) {
            m2.n("MicroMsg.ScanCameraLightDetector", e16, "start error: %s", e16.getMessage());
        }
    }
}
