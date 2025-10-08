package ld0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class h implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f297518d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f297519e;

    public h(a aVar, n nVar) {
        this.f297518d = aVar;
        this.f297519e = nVar;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        o oVar = o.f297536a;
        a eglEnvironment = this.f297518d;
        kotlin.jvm.internal.o.g(eglEnvironment, "eglEnvironment");
        EGLSurface eGLSurface = eglEnvironment.f297487b;
        if (eGLSurface != null) {
            EGL14.eglSwapBuffers(eglEnvironment.f297486a, eGLSurface);
            o.a(oVar, "eglSwapBuffers", null, 2, null);
        }
        this.f297519e.getClass();
    }
}
