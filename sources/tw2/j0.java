package tw2;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m0 f367493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m0 m0Var) {
        super(0);
        this.f367493d = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m0 m0Var = this.f367493d;
        if (m0Var.f367503i != 0 && m0Var.f367504m != 0) {
            System.nanoTime();
            if (m0Var.f367505n != null) {
                EGLDisplay eGLDisplay = m0Var.c().f374256a;
                EGLSurface eGLSurface = m0Var.f367505n;
                EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, m0Var.c().f374258c);
            }
            m0Var.f367502h.d(null);
            if (m0Var.f367505n != null) {
                EGL14.eglSwapBuffers(m0Var.c().f374256a, m0Var.f367505n);
            }
            if (System.currentTimeMillis() - m0Var.f367507p >= 30) {
                m0Var.f367511t.run();
            }
            System.nanoTime();
        }
        return oh5.f0.f319900a;
    }
}
