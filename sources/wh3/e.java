package wh3;

import com.tencent.mm.plugin.api.recordView.MMSightCameraGLSurfaceView;
import com.tencent.mm.sdk.platformtools.x3;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392091d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(l lVar) {
        super(1);
        this.f392091d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l lVar = this.f392091d;
        if (zBooleanValue) {
            lVar.z();
            MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView = lVar.A;
            if ((mMSightCameraGLSurfaceView != null ? mMSightCameraGLSurfaceView.getEglContext() : null) != null) {
                com.tencent.mm.plugin.api.recordView.m mVar = lVar.f392113x;
                if (mVar != null) {
                    MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView2 = lVar.A;
                    mVar.b(mMSightCameraGLSurfaceView2 != null ? mMSightCameraGLSurfaceView2.getEglContext() : null);
                    MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView3 = lVar.A;
                    if (mMSightCameraGLSurfaceView3 != null) {
                        mMSightCameraGLSurfaceView3.setVisibility(0);
                    }
                } else {
                    MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView4 = lVar.A;
                    if (mMSightCameraGLSurfaceView4 != null) {
                        mMSightCameraGLSurfaceView4.setVisibility(8);
                    }
                }
            } else {
                MMSightCameraGLSurfaceView mMSightCameraGLSurfaceView5 = lVar.A;
                if (mMSightCameraGLSurfaceView5 != null) {
                    mMSightCameraGLSurfaceView5.setOnEglEnableListener(new c(lVar));
                }
            }
            x3.i(new d(lVar), 100L);
        } else {
            t63.f fVar = lVar.f392110u;
            if (fVar != null) {
                fVar.a();
            }
        }
        return f0.f319900a;
    }
}
