package com.tencent.mm.plugin.mmsight.ui;

import android.widget.FrameLayout;
import com.tencent.mm.plugin.mmsight.ui.cameraglview.MMSightCameraGLSurfaceView;

/* loaded from: classes10.dex */
public class i2 implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SightCaptureUI f140548a;

    public i2(SightCaptureUI sightCaptureUI) {
        this.f140548a = sightCaptureUI;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void a() {
        v63.n nVar;
        SightCaptureUI sightCaptureUI = this.f140548a;
        if (sightCaptureUI.f140428h == 0 || (nVar = sightCaptureUI.f140431m) == null) {
            return;
        }
        nVar.q(true, false, 1);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void b() {
        v63.n nVar;
        SightCaptureUI sightCaptureUI = this.f140548a;
        if (sightCaptureUI.f140428h == 0 || (nVar = sightCaptureUI.f140431m) == null) {
            return;
        }
        nVar.q(false, false, 1);
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void c(float f16, float f17) {
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView;
        SightCaptureUI sightCaptureUI = this.f140548a;
        int i16 = sightCaptureUI.f140428h;
        if (i16 == 0 || i16 == 3 || i16 == 4 || (mMSightCameraGLSurfaceView = sightCaptureUI.D) == null) {
            return;
        }
        v63.n nVar = sightCaptureUI.f140431m;
        int width = mMSightCameraGLSurfaceView.getWidth();
        int height = sightCaptureUI.D.getHeight();
        if (eo.h.a(14)) {
            nVar.getClass();
        } else {
            v63.m mVar = nVar.P;
            mVar.removeMessages(4354);
            mVar.f379400b = f16;
            mVar.f379401c = f17;
            mVar.f379402d = width;
            mVar.f379403e = height;
            mVar.sendMessageDelayed(mVar.obtainMessage(4354, nVar.f379410h), 400L);
        }
        CameraFrontSightView cameraFrontSightView = sightCaptureUI.A;
        if (cameraFrontSightView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) cameraFrontSightView.getLayoutParams();
        CameraFrontSightView cameraFrontSightView2 = sightCaptureUI.A;
        layoutParams.leftMargin = ((int) f16) - (cameraFrontSightView2.f140320i / 2);
        layoutParams.topMargin = ((int) f17) - (cameraFrontSightView2.f140321m / 2);
        cameraFrontSightView2.setLayoutParams(layoutParams);
        CameraFrontSightView cameraFrontSightView3 = sightCaptureUI.A;
        cameraFrontSightView3.setVisibility(0);
        cameraFrontSightView3.f140316e = true;
        cameraFrontSightView3.f140317f = false;
        cameraFrontSightView3.f140318g = false;
        cameraFrontSightView3.f140319h = System.currentTimeMillis();
        cameraFrontSightView3.invalidate();
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.u
    public void d() throws Throwable {
        SightCaptureUI sightCaptureUI = this.f140548a;
        if (sightCaptureUI.f140428h == 0 || sightCaptureUI.f140430l1 <= 1) {
            return;
        }
        sightCaptureUI.f140431m.P.removeMessages(4354);
        sightCaptureUI.X6();
    }
}
