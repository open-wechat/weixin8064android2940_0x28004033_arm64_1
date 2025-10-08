package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;

/* loaded from: classes13.dex */
public class h3 implements xa4.b {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140544d;

    public h3(SightCaptureUI sightCaptureUI) {
        this.f140544d = sightCaptureUI;
    }

    @Override // xa4.b
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i16, int i17) {
        z63.c cVar;
        SightCaptureUI sightCaptureUI = this.f140544d;
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = sightCaptureUI.E.f442062b;
        if (mMSightCameraGLSurfaceView != null && (cVar = mMSightCameraGLSurfaceView.f140505d) != null) {
            cVar.f442086u = true;
            mMSightCameraGLSurfaceView.requestRender();
        }
        sightCaptureUI.f140433o.setTextureChangeCallback(null);
    }
}
