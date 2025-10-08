package u75;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class y3 implements d85.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l85.d f371269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h85.g f371270b;

    public y3(l85.d dVar, h85.g gVar) {
        this.f371269a = dVar;
        this.f371270b = gVar;
    }

    public boolean a() {
        l85.d dVar = this.f371269a;
        EGLDisplay eGLDisplay = dVar.f296748a;
        EGLSurface eGLSurface = this.f371270b.f259937c;
        EGLSurface eGLSurface2 = eGLSurface == null ? EGL14.EGL_NO_SURFACE : eGLSurface;
        if (eGLSurface == null) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        }
        return EGL14.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface, dVar.f296750c);
    }

    public boolean b(String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        l85.d dVar = this.f371269a;
        EGLDisplay eGLDisplay = dVar.f296748a;
        h85.g gVar = this.f371270b;
        EGLSurface eGLSurface = gVar.f259937c;
        if (eGLSurface == null) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, System.nanoTime());
        l85.c cVar = l85.c.f296746a;
        EGLSurface eGLSurface2 = gVar.f259937c;
        if (eGLSurface2 == null) {
            eGLSurface2 = EGL14.EGL_NO_SURFACE;
        }
        if (cVar.b(dVar.f296748a, eGLSurface2)) {
            return true;
        }
        n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", "swapBufferWithCheck: " + tag + " error", new Object[0]);
        return false;
    }
}
