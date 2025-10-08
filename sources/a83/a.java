package a83;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f1576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f1577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f1578f;

    public a(k kVar, f fVar, Runnable runnable) {
        this.f1576d = kVar;
        this.f1577e = fVar;
        this.f1578f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        um0.h hVar;
        um0.h hVar2;
        EGLSurface eGLSurface;
        if (!((i) this.f1576d).f1588a.f13047e) {
            m2.j("MicroMsg.MTR.GLDispatcher", "surface not inUse " + ((i) this.f1576d).f1588a, null);
            return;
        }
        f fVar = this.f1577e;
        x73.f fVar2 = fVar.f1582e;
        b83.c cVar = ((i) this.f1576d).f1588a;
        fVar.getClass();
        if (fVar2 != null && (hVar2 = fVar2.f421263e) != null) {
            if (cVar.f13047e && ((eGLSurface = cVar.f13045c) == null || o.b(eGLSurface, EGL14.EGL_NO_SURFACE))) {
                b83.d dVarA = cVar.a();
                if ((dVarA != null ? dVarA.getRenderTarget() : null) != null) {
                    m2.j("MicroMsg.MTR.GLDispatcher", "eglCreateSurface for " + cVar, null);
                    b83.d dVarA2 = cVar.a();
                    Object renderTarget = dVarA2 != null ? dVarA2.getRenderTarget() : null;
                    if (renderTarget != null) {
                        cVar.f13045c = um0.i.f374260a.i(hVar2.f374256a, renderTarget);
                        EGLDisplay eGLDisplay = hVar2.f374256a;
                        o.g(eGLDisplay, "<set-?>");
                        cVar.f13046d = eGLDisplay;
                    }
                }
            }
            EGLDisplay eGLDisplay2 = hVar2.f374256a;
            EGLSurface eGLSurface2 = cVar.f13045c;
            EGLSurface eGLSurface3 = eGLSurface2 == null ? EGL14.EGL_NO_SURFACE : eGLSurface2;
            if (eGLSurface2 == null) {
                eGLSurface2 = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface2, hVar2.f374258c);
        }
        this.f1578f.run();
        f fVar3 = this.f1577e;
        x73.f fVar4 = fVar3.f1582e;
        b83.c cVar2 = ((i) this.f1576d).f1588a;
        fVar3.getClass();
        if (fVar4 != null && (hVar = fVar4.f421263e) != null) {
            um0.g gVar = um0.i.f374260a;
            EGLDisplay eGLDisplay3 = hVar.f374256a;
            EGLSurface eGLSurface4 = cVar2.f13045c;
            if (eGLSurface4 == null) {
                eGLSurface4 = EGL14.EGL_NO_SURFACE;
            }
            gVar.v(eGLDisplay3, eGLSurface4);
        }
        b83.d dVarA3 = ((i) this.f1576d).f1588a.a();
        if (dVarA3 != null) {
            dVarA3.a();
        }
    }
}
