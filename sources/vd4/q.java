package vd4;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f381113a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f381114b;

    /* renamed from: c, reason: collision with root package name */
    public EGLSurface f381115c;

    /* renamed from: d, reason: collision with root package name */
    public final p f381116d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f381117e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f381118f;

    public q(Surface surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f381113a = "MicroMsg.OpenGLSurface@" + hashCode();
        this.f381115c = EGL14.EGL_NO_SURFACE;
        this.f381116d = new p();
        this.f381118f = new Object();
        d(0, 0, i16, i17);
        this.f381114b = surface;
    }

    public final EGLSurface a() {
        EGLSurface eglSurface = this.f381115c;
        kotlin.jvm.internal.o.f(eglSurface, "eglSurface");
        return eglSurface;
    }

    public final boolean b() {
        Object obj = this.f381114b;
        if (obj == null) {
            return false;
        }
        if (obj instanceof SurfaceTexture) {
            return (eo.h.c(26) && ((SurfaceTexture) obj).isReleased()) ? false : true;
        }
        if (obj instanceof Surface) {
            return ((Surface) obj).isValid();
        }
        return false;
    }

    public final void c(boolean z16) {
        m2.j(this.f381113a, "markSurfaceRemoved:" + z16, null);
        synchronized (this.f381118f) {
            this.f381117e = z16;
        }
    }

    public final void d(int i16, int i17, int i18, int i19) {
        p pVar = this.f381116d;
        pVar.getClass();
        pVar.getClass();
        pVar.f381082a = i18;
        pVar.f381083b = i19;
    }

    public q(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        this.f381113a = "MicroMsg.OpenGLSurface@" + hashCode();
        this.f381115c = EGL14.EGL_NO_SURFACE;
        this.f381116d = new p();
        this.f381118f = new Object();
        d(0, 0, i16, i17);
        this.f381114b = surface;
    }

    public q(int i16, int i17, int i18, int i19) {
        this.f381113a = "MicroMsg.OpenGLSurface@" + hashCode();
        this.f381115c = EGL14.EGL_NO_SURFACE;
        this.f381116d = new p();
        this.f381118f = new Object();
        d(i16, i17, i18, i19);
    }
}
