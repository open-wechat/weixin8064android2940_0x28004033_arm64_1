package ls0;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class q2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final q2 f299937d = new q2();

    @Override // java.lang.Runnable
    public final void run() {
        EGLSurface eGLSurface;
        um0.h hVar = w2.f300105g;
        if (hVar == null) {
            return;
        }
        if ((hVar != null ? hVar.f374256a : null) == null || hVar.f374257b == null || kotlin.jvm.internal.o.b(hVar.f374258c, EGL14.EGL_NO_CONTEXT)) {
            return;
        }
        EGLDisplay eGLDisplay = hVar.f374256a;
        EGLSurface eGLSurface2 = hVar.f374257b;
        if (!EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, hVar.f374258c)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMJCaptureSessionPreload", "destroyWindowSurface eglMakeCurrent failed", null);
        } else if (!kotlin.jvm.internal.o.b(w2.f300109n, EGL14.EGL_NO_SURFACE) && (eGLSurface = w2.f300109n) != null) {
            EGL14.eglDestroySurface(hVar.f374256a, eGLSurface);
            w2.f300109n = null;
        }
        w2.f300113r = false;
        w2.f300114s = m2.f299815f;
    }
}
