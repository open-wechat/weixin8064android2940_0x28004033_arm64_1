package to1;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f366147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f366148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f366149f;

    public a(k kVar, f fVar, Runnable runnable) {
        this.f366147d = kVar;
        this.f366148e = fVar;
        this.f366149f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        um0.h hVar;
        um0.h hVar2;
        EGLSurface eGLSurface;
        if (!((i) this.f366147d).f366159a.f374632e) {
            m2.j("MicroMsg.MTR.GLDispatcher", "surface not inUse " + ((i) this.f366147d).f366159a, null);
            return;
        }
        f fVar = this.f366148e;
        qo1.f fVar2 = fVar.f366153e;
        uo1.b bVar = ((i) this.f366147d).f366159a;
        fVar.getClass();
        if (fVar2 != null && (hVar2 = fVar2.f338361e) != null) {
            if (bVar.f374632e && ((eGLSurface = bVar.f374630c) == null || o.b(eGLSurface, EGL14.EGL_NO_SURFACE))) {
                uo1.c cVarA = bVar.a();
                if ((cVarA != null ? ((y2) cVarA).getRenderTarget() : null) != null) {
                    m2.j("MicroMsg.MTR.GLDispatcher", "eglCreateSurface for " + bVar, null);
                    uo1.c cVarA2 = bVar.a();
                    Object renderTarget = cVarA2 != null ? ((y2) cVarA2).getRenderTarget() : null;
                    if (renderTarget != null) {
                        bVar.f374630c = um0.i.f374260a.i(hVar2.f374256a, renderTarget);
                        EGLDisplay eGLDisplay = hVar2.f374256a;
                        o.g(eGLDisplay, "<set-?>");
                        bVar.f374631d = eGLDisplay;
                    }
                }
            }
            EGLDisplay eGLDisplay2 = hVar2.f374256a;
            EGLSurface eGLSurface2 = bVar.f374630c;
            EGLSurface eGLSurface3 = eGLSurface2 == null ? EGL14.EGL_NO_SURFACE : eGLSurface2;
            if (eGLSurface2 == null) {
                eGLSurface2 = EGL14.EGL_NO_SURFACE;
            }
            EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface3, eGLSurface2, hVar2.f374258c);
        }
        this.f366149f.run();
        f fVar3 = this.f366148e;
        qo1.f fVar4 = fVar3.f366153e;
        uo1.b bVar2 = ((i) this.f366147d).f366159a;
        fVar3.getClass();
        if (fVar4 != null && (hVar = fVar4.f338361e) != null) {
            um0.g gVar = um0.i.f374260a;
            EGLDisplay eGLDisplay3 = hVar.f374256a;
            EGLSurface eGLSurface4 = bVar2.f374630c;
            if (eGLSurface4 == null) {
                eGLSurface4 = EGL14.EGL_NO_SURFACE;
            }
            gVar.v(eGLDisplay3, eGLSurface4);
        }
        ((i) this.f366147d).f366159a.a();
    }
}
