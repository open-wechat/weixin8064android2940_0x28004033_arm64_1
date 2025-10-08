package a95;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w0 implements g95.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k95.g f1962a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m95.d f1963b;

    public w0(k95.g gVar, m95.d dVar) {
        this.f1962a = gVar;
        this.f1963b = dVar;
    }

    public boolean a() {
        EGLSurface eGLSurface = this.f1962a.f287888c;
        if (eGLSurface == null) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        }
        m95.d dVar = this.f1963b;
        if (EGL14.eglMakeCurrent(dVar.f303665a, eGLSurface, eGLSurface, dVar.f303667c)) {
            if (kotlin.jvm.internal.o.b(EGL14.eglGetCurrentContext(), dVar.f303667c)) {
                return true;
            }
            m2.e("MicroMsg.MVR.VoIPMPRenderLogic", "Context binding verification failed", null);
            return false;
        }
        m2.e("MicroMsg.MVR.VoIPMPRenderLogic", "eglMakeCurrent failed: " + EGL14.eglGetError(), null);
        return false;
    }

    public boolean b(String tag) {
        boolean zEglSwapBuffers;
        kotlin.jvm.internal.o.g(tag, "tag");
        m95.d dVar = this.f1963b;
        EGLDisplay eGLDisplay = dVar.f303665a;
        k95.g gVar = this.f1962a;
        EGLSurface eGLSurface = gVar.f287888c;
        if (eGLSurface == null) {
            eGLSurface = EGL14.EGL_NO_SURFACE;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, System.nanoTime());
        m95.c cVar = m95.c.f303663a;
        EGLSurface eGLSurface2 = gVar.f287888c;
        if (eGLSurface2 == null) {
            eGLSurface2 = EGL14.EGL_NO_SURFACE;
        }
        m95.b bVar = (m95.b) m95.c.f303664b;
        bVar.getClass();
        EGLDisplay eGLDisplay2 = dVar.f303665a;
        if (eGLDisplay2 == null || eGLSurface2 == null) {
            zEglSwapBuffers = false;
        } else {
            zEglSwapBuffers = EGL14.eglSwapBuffers(eGLDisplay2, eGLSurface2);
            m95.b.a(bVar, "eglSwapBuffers", null, 2, null);
        }
        if (zEglSwapBuffers) {
            return true;
        }
        m2.e("MicroMsg.MVR.VoIPMPRenderLogic", "swapBufferWithCheck: " + tag + " error", null);
        return false;
    }
}
