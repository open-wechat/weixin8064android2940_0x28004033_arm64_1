package hn0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLTextureView;
import oh5.f0;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ CameraPreviewGLTextureView f263417d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(CameraPreviewGLTextureView cameraPreviewGLTextureView) {
        super(0);
        this.f263417d = cameraPreviewGLTextureView;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTextureB;
        CameraPreviewGLTextureView cameraPreviewGLTextureView = this.f263417d;
        in0.d dVar = cameraPreviewGLTextureView.f64941t;
        if (dVar != null && (surfaceTextureB = dVar.b()) != null) {
            surfaceTextureB.updateTexImage();
        }
        pm0.c renderer = cameraPreviewGLTextureView.getRenderer();
        if (renderer != null) {
            renderer.onDrawFrame(null);
        }
        um0.h hVar = cameraPreviewGLTextureView.f64933i;
        if (hVar != null) {
            EGLExt.eglPresentationTimeANDROID(hVar.f374256a, hVar.f374257b, System.nanoTime());
            EGL14.eglSwapBuffers(hVar.f374256a, hVar.f374257b);
        }
        return f0.f319900a;
    }
}
