package ri0;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class z0 {

    /* renamed from: a */
    public final EGLContext f346289a;

    /* renamed from: b */
    public int f346290b;

    /* renamed from: c */
    public int f346291c;

    /* renamed from: d */
    public final di5.l f346292d;

    /* renamed from: e */
    public final Handler f346293e;

    /* renamed from: f */
    public final HandlerThread f346294f;

    /* renamed from: g */
    public f1 f346295g;

    /* renamed from: h */
    public SurfaceTexture f346296h;

    /* renamed from: i */
    public u0 f346297i;

    /* renamed from: j */
    public di5.q f346298j;

    /* renamed from: k */
    public Surface f346299k;

    /* renamed from: l */
    public um0.h f346300l;

    /* renamed from: m */
    public volatile boolean f346301m;

    public z0(EGLContext eGLContext, int i16, int i17, di5.l init) {
        kotlin.jvm.internal.o.g(init, "init");
        this.f346289a = eGLContext;
        this.f346290b = i16;
        this.f346291c = i17;
        this.f346292d = init;
        String str = "LiveScreenShareRender" + hashCode();
        int i18 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, 10);
        this.f346294f = handlerThreadA;
        this.f346297i = u0.f346233e;
        m2.j("LiveScreenShareRender", "eglContext:" + eGLContext + ", device size is " + this.f346290b + " and " + this.f346291c, null);
        handlerThreadA.start();
        this.f346293e = new Handler(handlerThreadA.getLooper());
        c(new t0(this));
    }

    public static final void a(z0 z0Var) {
        lm0.c cVar;
        di5.q qVar;
        z0Var.f346301m = true;
        synchronized (z0Var) {
            try {
                if (z0Var.f346301m) {
                    z0Var.f346301m = false;
                    try {
                        SurfaceTexture surfaceTexture = z0Var.f346296h;
                        if (surfaceTexture != null) {
                            surfaceTexture.updateTexImage();
                        }
                    } catch (Exception unused) {
                        m2.j("LiveScreenShareRender", "render Image update", null);
                    }
                }
                z0Var.b();
                f1 f1Var = z0Var.f346295g;
                if (f1Var != null) {
                    f1Var.o();
                }
                um0.h hVar = z0Var.f346300l;
                if (hVar != null) {
                    EGL14.eglSwapBuffers(hVar.f374256a, hVar.f374257b);
                }
            } catch (Exception e16) {
                m2.e("LiveScreenShareRender", "render error in " + e16, null);
            }
        }
        f1 f1Var2 = z0Var.f346295g;
        if (f1Var2 == null || (cVar = f1Var2.f346939i) == null || (qVar = z0Var.f346298j) == null) {
            return;
        }
        qVar.invoke(Integer.valueOf(cVar.f298746e), Integer.valueOf(z0Var.f346290b), Integer.valueOf(z0Var.f346291c));
    }

    public final void b() {
        um0.h hVar = this.f346300l;
        if (hVar != null) {
            EGLDisplay eGLDisplay = hVar.f374256a;
            EGLSurface eGLSurface = hVar.f374257b;
            if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, hVar.f374258c)) {
                return;
            }
            m2.e("LiveScreenShareRender", "makeEGLCurrent failed ", null);
        }
    }

    public final void c(final di5.a aVar) {
        if (!this.f346294f.isAlive()) {
            m2.e("LiveScreenShareRender", "queue in error", null);
        } else {
            this.f346293e.post(new Runnable(aVar) { // from class: ri0.v0

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f346248d;

                {
                    kotlin.jvm.internal.o.g(aVar, "function");
                    this.f346248d = aVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f346248d.invoke();
                }
            });
        }
    }

    public final void d(int i16, int i17) {
        f1 f1Var = this.f346295g;
        if (f1Var != null) {
            f1Var.w(i16, i17);
        }
        SurfaceTexture surfaceTexture = this.f346296h;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i16, i17);
        }
        if (i16 > i17) {
            f1 f1Var2 = this.f346295g;
            if (f1Var2 != null) {
                f1Var2.f346944n = 0;
            }
            if (f1Var2 != null) {
                f1Var2.f346946p = true;
            }
            if (f1Var2 != null) {
                f1Var2.u(i16, i17);
            }
            f1 f1Var3 = this.f346295g;
            if (f1Var3 != null) {
                f1Var3.t(i16, i17);
            }
        } else {
            f1 f1Var4 = this.f346295g;
            if (f1Var4 != null) {
                f1Var4.f346944n = 0;
            }
            if (f1Var4 != null) {
                f1Var4.f346946p = true;
            }
            if (f1Var4 != null) {
                f1Var4.u(i16, i17);
            }
            f1 f1Var5 = this.f346295g;
            if (f1Var5 != null) {
                f1Var5.t(i16, i17);
            }
        }
        this.f346290b = i16;
        this.f346291c = i17;
    }

    public final void e(int i16, Size drawSize, Size textureSize, Point point) {
        kotlin.jvm.internal.o.g(drawSize, "drawSize");
        kotlin.jvm.internal.o.g(textureSize, "textureSize");
        kotlin.jvm.internal.o.g(point, "point");
        if (this.f346295g != null) {
            c(new w0(this, i16, textureSize, point, drawSize));
        }
    }

    public final void f(u0 original) {
        kotlin.jvm.internal.o.g(original, "original");
        if (this.f346297i != original) {
            StringBuilder sb6 = new StringBuilder("updateRenderOriginal ");
            sb6.append(original);
            sb6.append(",Renderer info:");
            f1 f1Var = this.f346295g;
            sb6.append(f1Var != null ? f1Var.C() : null);
            m2.j("LiveScreenShareRender", sb6.toString(), null);
            this.f346297i = original;
            f1 f1Var2 = this.f346295g;
            if (f1Var2 != null) {
                f1Var2.P++;
            }
        }
    }
}
