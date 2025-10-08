package hn0;

import android.opengl.GLSurfaceView;
import com.tencent.mm.media.widget.camerarecordview.preview.CameraPreviewGLSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes13.dex */
public final class c implements GLSurfaceView.Renderer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CameraPreviewGLSurfaceView f263386a;

    public c(CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView) {
        this.f263386a = cameraPreviewGLSurfaceView;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        int i16 = CameraPreviewGLSurfaceView.f64929g;
        CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = this.f263386a;
        cameraPreviewGLSurfaceView.getClass();
        in0.d dVar = cameraPreviewGLSurfaceView.f64931e;
        if (dVar != null) {
            dVar.d(gl10);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i16, int i17) {
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "onSurfaceChanged width:" + i16 + " height:" + i17, new Object[0]);
        CameraPreviewGLSurfaceView cameraPreviewGLSurfaceView = this.f263386a;
        in0.d dVar = cameraPreviewGLSurfaceView.f64931e;
        if (dVar != null) {
            dVar.f271215a.t(new in0.a(dVar, new b(cameraPreviewGLSurfaceView, gl10, i16, i17), true, 0));
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        m2.o("MicroMsg.CameraPreviewGLSurfaceView", "onSurfaceCreated", new Object[0]);
        in0.d dVar = this.f263386a.f64931e;
        if (dVar != null) {
            dVar.f(gl10, eGLConfig);
        }
    }
}
