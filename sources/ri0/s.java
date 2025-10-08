package ri0;

import android.opengl.EGL14;
import android.opengl.EGLSurface;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j0 j0Var) {
        super(0);
        this.f346222d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var = this.f346222d;
        EGLSurface eGLSurface = j0Var.f346180n;
        if (eGLSurface != null) {
            um0.h hVar = j0Var.f346178i;
            EGL14.eglDestroySurface(hVar != null ? hVar.f374256a : null, eGLSurface);
        }
        j1 j1Var = j0Var.f346182p;
        if (j1Var != null) {
            j1Var.n(true);
        }
        in0.d dVar = j0Var.f346179m;
        if (dVar != null) {
            in0.d.h(dVar, false, false, 2, null);
        }
        um0.h hVar2 = j0Var.f346178i;
        if (hVar2 != null) {
            um0.i.f374260a.s(hVar2);
        }
        j0Var.f346177h.removeCallbacksAndMessages(null);
        j0Var.f346176g.quitSafely();
        return oh5.f0.f319900a;
    }
}
