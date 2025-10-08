package wh3;

import com.tencent.mm.plugin.api.recordView.MMSightCameraGLSurfaceView;

/* loaded from: classes13.dex */
public final class i implements com.tencent.mm.plugin.api.recordView.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f392096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMSightCameraGLSurfaceView f392097b;

    public i(l lVar, MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView) {
        this.f392096a = lVar;
        this.f392097b = mMSightCameraGLSurfaceView;
    }

    @Override // com.tencent.mm.plugin.api.recordView.d
    public final void o() {
        l lVar = this.f392096a;
        com.tencent.mm.plugin.api.recordView.m mVar = lVar.f392113x;
        if (mVar != null) {
            mVar.b(this.f392097b.getEglContext());
        }
        MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = lVar.A;
        if (mMSightCameraGLSurfaceView != null) {
            mMSightCameraGLSurfaceView.setOnEglEnableListener(null);
        }
    }
}
