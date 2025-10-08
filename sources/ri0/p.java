package ri0;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(j0 j0Var) {
        super(0);
        this.f346212d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var = this.f346212d;
        um0.h hVar = j0Var.f346178i;
        EGLDisplay eGLDisplay = hVar != null ? hVar.f374256a : null;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, hVar != null ? hVar.f374258c : null);
        EGLSurface eGLSurface2 = j0Var.f346180n;
        if (eGLSurface2 != null) {
            um0.h hVar2 = j0Var.f346178i;
            if ((hVar2 != null ? hVar2.f374256a : null) != null) {
                EGL14.eglDestroySurface(hVar2 != null ? hVar2.f374256a : null, eGLSurface2);
                j0Var.f346180n = null;
                j0Var.f346181o = null;
            }
        }
        return oh5.f0.f319900a;
    }
}
