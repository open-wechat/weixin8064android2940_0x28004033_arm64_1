package hn0;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.HandlerThread;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f263392d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar) {
        super(0);
        this.f263392d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f263392d;
        pm0.c cVar = kVar.f263403h;
        if (cVar != null) {
            pm0.c.o(cVar, false, 1, null);
        }
        kVar.f263403h = null;
        um0.h hVar = kVar.f263399d;
        if (hVar != null) {
            EGL14.eglDestroyContext(hVar.f374256a, hVar.f374258c);
            EGL14.eglDestroySurface(hVar.f374256a, hVar.f374257b);
            hVar.f374257b = EGL14.EGL_NO_SURFACE;
            EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
            kotlin.jvm.internal.o.f(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
            hVar.f374258c = EGL_NO_CONTEXT;
            HandlerThread handlerThread = kVar.f263401f;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            kVar.f263401f = null;
            kVar.f263402g = null;
        }
        return f0.f319900a;
    }
}
