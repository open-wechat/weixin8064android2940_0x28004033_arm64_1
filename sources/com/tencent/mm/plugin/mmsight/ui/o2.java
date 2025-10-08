package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public class o2 implements xa4.b {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140583d;

    public o2(SightCaptureUI sightCaptureUI) {
        this.f140583d = sightCaptureUI;
    }

    @Override // xa4.b
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "callback onSurfaceTextureAvailable set local surface: %s", surfaceTexture);
        SightCaptureUI sightCaptureUI = this.f140583d;
        sightCaptureUI.f140457z = surfaceTexture;
        if (sightCaptureUI.R6(false)) {
            sightCaptureUI.Z6(1);
        } else {
            sightCaptureUI.Z6(8);
        }
    }
}
