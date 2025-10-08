package wh3;

import com.tencent.mm.plugin.api.recordView.MMSightCameraGLSurfaceView;

/* loaded from: classes13.dex */
public final class c implements com.tencent.mm.plugin.api.recordView.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f392089a;

    public c(l lVar) {
        this.f392089a = lVar;
    }

    @Override // com.tencent.mm.plugin.api.recordView.d
    public final void o() {
        l lVar = this.f392089a;
        com.tencent.mm.plugin.api.recordView.m mVar = lVar.f392113x;
        if (mVar != null) {
            if (mVar != null) {
                MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = lVar.A;
                mVar.b(mMSightCameraGLSurfaceView != null ? mMSightCameraGLSurfaceView.getEglContext() : null);
            }
            MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView2 = lVar.A;
            if (mMSightCameraGLSurfaceView2 != null) {
                mMSightCameraGLSurfaceView2.setVisibility(0);
            }
        } else {
            MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView3 = lVar.A;
            if (mMSightCameraGLSurfaceView3 != null) {
                mMSightCameraGLSurfaceView3.setVisibility(8);
            }
        }
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView4 = lVar.A;
        if (mMSightCameraGLSurfaceView4 != null) {
            mMSightCameraGLSurfaceView4.setOnEglEnableListener(null);
        }
    }
}
