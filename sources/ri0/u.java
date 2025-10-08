package ri0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(j0 j0Var) {
        super(0);
        this.f346231d = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTextureB;
        j0 j0Var = this.f346231d;
        in0.d dVar = j0Var.f346179m;
        if (dVar != null && (surfaceTextureB = dVar.b()) != null) {
            surfaceTextureB.updateTexImage();
        }
        Object obj = j0Var.f346181o;
        if (obj != null) {
            if (j0Var.f346180n == null) {
                if ((obj instanceof Surface) && !((Surface) obj).isValid()) {
                    j0Var.f346180n = null;
                } else if (!(obj instanceof SurfaceHolder) || ((SurfaceHolder) obj).getSurface().isValid()) {
                    m2.j("MicroMsg.LiveCoreRender", "makeOutputSurface", null);
                    um0.g gVar = um0.i.f374260a;
                    um0.h hVar = j0Var.f346178i;
                    kotlin.jvm.internal.o.d(hVar);
                    EGLSurface eGLSurfaceI = gVar.i(hVar.f374256a, obj);
                    j0Var.f346180n = eGLSurfaceI;
                    um0.h hVar2 = j0Var.f346178i;
                    EGL14.eglMakeCurrent(hVar2 != null ? hVar2.f374256a : null, eGLSurfaceI, eGLSurfaceI, hVar2 != null ? hVar2.f374258c : null);
                } else {
                    j0Var.f346180n = null;
                }
            }
            in0.d dVar2 = j0Var.f346179m;
            if (dVar2 != null) {
                dVar2.d(null);
            }
            um0.h hVar3 = j0Var.f346178i;
            if (hVar3 != null) {
                EGLDisplay eGLDisplay = hVar3.f374256a;
                EGLSurface eGLSurface = j0Var.f346180n;
                if (eGLSurface == null) {
                    eGLSurface = hVar3.f374257b;
                }
                EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
            }
        }
        return oh5.f0.f319900a;
    }
}
