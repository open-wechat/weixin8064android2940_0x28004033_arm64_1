package ls0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;

/* loaded from: classes13.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final v2 f300073d = new v2();

    @Override // java.lang.Runnable
    public final void run() {
        um0.h hVar = w2.f300105g;
        if (hVar != null) {
            EGLDisplay eGLDisplay = hVar.f374256a;
            EGLSurface eGLSurface = hVar.f374257b;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, hVar.f374258c);
            lm0.c cVar = w2.f300106h;
            if (cVar != null) {
                GLES20.glDeleteTextures(1, new int[]{cVar.f298746e}, 0);
            }
            n2 n2Var = w2.f300108m;
            if (n2Var != null) {
                GLES20.glDeleteProgram(n2Var.f299855e);
                int i16 = n2Var.f299854d;
                if (i16 != -1) {
                    GLES20.glDeleteFramebuffers(1, new int[]{i16}, 0);
                }
                int i17 = n2Var.f299853c;
                if (i17 != -1) {
                    GLES20.glDeleteTextures(1, new int[]{i17}, 0);
                }
            }
            EGL14.eglDestroySurface(hVar.f374256a, hVar.f374257b);
            EGL14.eglDestroyContext(hVar.f374256a, hVar.f374258c);
            SurfaceTexture surfaceTexture = w2.f300107i;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMJCaptureSessionPreload", "release EGLEnvironment", null);
        w2.f300105g = null;
    }
}
