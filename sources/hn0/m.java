package hn0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLTextureView;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CameraPreviewGLTextureView f263413d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(CameraPreviewGLTextureView cameraPreviewGLTextureView) {
        super(0);
        this.f263413d = cameraPreviewGLTextureView;
    }

    @Override // di5.a
    public Object invoke() {
        CameraPreviewGLTextureView cameraPreviewGLTextureView = this.f263413d;
        pm0.c renderer = cameraPreviewGLTextureView.getRenderer();
        if (renderer != null) {
            pm0.c.o(renderer, false, 1, null);
        }
        um0.h hVar = cameraPreviewGLTextureView.f64933i;
        if (hVar != null) {
            EGL14.eglDestroyContext(hVar.f374256a, hVar.f374258c);
            EGL14.eglDestroySurface(hVar.f374256a, hVar.f374257b);
            Surface surface = cameraPreviewGLTextureView.f64935n;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = cameraPreviewGLTextureView.f64934m;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            HandlerThread handlerThread = cameraPreviewGLTextureView.f64938q;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            cameraPreviewGLTextureView.f64938q = null;
            cameraPreviewGLTextureView.f64939r = null;
        }
        return f0.f319900a;
    }
}
