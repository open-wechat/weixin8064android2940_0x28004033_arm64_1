package com.tencent.mm.plugin.appbrand.jsapi.video.videoview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import c71.m1;
import c71.s1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import m71.e;
import m71.f;
import m71.g;
import m71.j;
import m71.l;
import m71.m;
import m71.n;
import m71.p;
import m71.q;
import rd5.t0;
import t71.a;
import t71.a0;
import t71.b;
import t71.b0;
import t71.c;
import t71.c0;
import t71.d;
import t71.d0;
import t71.e0;
import t71.f0;
import t71.h;
import t71.i;
import t71.k;
import t71.z;

/* loaded from: classes14.dex */
public abstract class AbstractVideoTextureView extends TextureView implements e0 {
    public static final /* synthetic */ int Q = 0;
    public final m A;
    public final n B;
    public final f C;
    public final l D;
    public final g E;
    public final j F;
    public long G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f78742J;
    public final TextureView.SurfaceTextureListener K;
    public boolean L;
    public long M;
    public final f0 N;
    public float P;

    /* renamed from: d, reason: collision with root package name */
    public String f78743d;

    /* renamed from: e, reason: collision with root package name */
    public int f78744e;

    /* renamed from: f, reason: collision with root package name */
    public Surface f78745f;

    /* renamed from: g, reason: collision with root package name */
    public e f78746g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f78747h;

    /* renamed from: i, reason: collision with root package name */
    public int f78748i;

    /* renamed from: m, reason: collision with root package name */
    public int f78749m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f78750n;

    /* renamed from: o, reason: collision with root package name */
    public z f78751o;

    /* renamed from: p, reason: collision with root package name */
    public d0 f78752p;

    /* renamed from: q, reason: collision with root package name */
    public b0 f78753q;

    /* renamed from: r, reason: collision with root package name */
    public a0 f78754r;

    /* renamed from: s, reason: collision with root package name */
    public c0 f78755s;

    /* renamed from: t, reason: collision with root package name */
    public long f78756t;

    /* renamed from: u, reason: collision with root package name */
    public long f78757u;

    /* renamed from: v, reason: collision with root package name */
    public int f78758v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f78759w;

    /* renamed from: x, reason: collision with root package name */
    public s1 f78760x;

    /* renamed from: y, reason: collision with root package name */
    public final q f78761y;

    /* renamed from: z, reason: collision with root package name */
    public final p f78762z;

    public AbstractVideoTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void a(SurfaceTexture surfaceTexture) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, null);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, surfaceTexture, new int[]{12344});
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        egl10.eglSwapBuffers(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
    }

    public abstract e b();

    public boolean c() {
        e eVar = this.f78746g;
        boolean zIsPlaying = (eVar == null || !this.f78747h || this.I || this.f78742J) ? false : eVar.isPlaying();
        d("is playing result [%b] pauseWhenUpdated[%b] mIsPrepared[%b]", Boolean.valueOf(zIsPlaying), Boolean.valueOf(this.I), Boolean.valueOf(this.f78747h));
        return zIsPlaying;
    }

    public final void d(String str, Object... objArr) {
        Objects.toString(this.f78760x);
    }

    public final void e(String str, Object... objArr) {
        m2.j("MicroMsg.Video.AbstractVideoTextureView", this.f78760x + " " + str, objArr);
    }

    public final void f(Throwable th6, String str, Object... objArr) {
        m2.n("MicroMsg.Video.AbstractVideoTextureView", th6, this.f78760x + " " + str, objArr);
    }

    public final void g(String str, Object... objArr) {
        m2.s("MicroMsg.Video.AbstractVideoTextureView", this.f78760x + " " + str, objArr);
    }

    @Override // t71.e0
    public int getCurrentPosition() {
        e eVar = this.f78746g;
        return (eVar == null || !this.f78747h) ? eVar == null ? -1 : 0 : eVar.getCurrentPosition();
    }

    public int getDownloadPercent() {
        return this.f78758v;
    }

    @Override // t71.e0
    public int getDuration() {
        e eVar = this.f78746g;
        if (eVar == null || !this.f78747h) {
            this.f78744e = -1;
            return -1;
        }
        int i16 = this.f78744e;
        if (i16 > 0) {
            return i16;
        }
        int duration = eVar.getDuration();
        this.f78744e = duration;
        return duration;
    }

    public double getLastProgresstime() {
        return 0.0d;
    }

    public long getLastSurfaceUpdateTime() {
        return this.G;
    }

    @Override // t71.e0
    public String getVideoPath() {
        return this.f78743d;
    }

    public final void h() {
        if (x8.K0(this.f78743d) || this.f78745f == null) {
            e("MicroMsg.Video.AbstractVideoTextureView", "openVideo, try later, url:%s, surface:%s", this.f78743d, this.f78745f);
            return;
        }
        j();
        e("MicroMsg.Video.AbstractVideoTextureView", "open video %s", this.f78743d);
        try {
            e eVarB = b();
            this.f78746g = eVarB;
            eVarB.x(this.A);
            this.f78746g.p(this.f78761y);
            this.f78746g.b(this.f78762z);
            this.f78747h = false;
            this.f78744e = -1;
            this.f78758v = 0;
            this.f78746g.i(this.E);
            this.f78746g.o(this.F);
            this.f78746g.g(this.B);
            this.f78746g.l(this.C);
            this.f78746g.q(this.D);
            h hVar = new h(this);
            if (x8.K0(this.f78743d)) {
                hVar.run();
            } else {
                this.f78746g.setMinBufferDuration(this.M);
                this.f78746g.z(this.f78743d, null, new i(this, hVar));
            }
            e("open video success player[%s]", this.f78746g);
        } catch (Exception e16) {
            f(e16, "prepare async error path", new Object[0]);
            z zVar = this.f78751o;
            if (zVar != null) {
                ((AbstractVideoView) zVar).n(-1, -1);
            }
        }
    }

    public void i() {
        e eVar = this.f78746g;
        if (eVar != null && this.f78747h && eVar.isPlaying()) {
            d("pause video.", new Object[0]);
            this.f78746g.pause();
        }
        this.f78750n = false;
    }

    public final void j() {
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(this.f78747h);
        objArr[1] = Boolean.valueOf(this.f78746g == null);
        e("release media player isPrepared[%b] player is null[%b] ", objArr);
        e eVar = this.f78746g;
        if (eVar != null) {
            eVar.o(null);
            this.f78746g.p(null);
            this.f78746g.b(null);
            try {
                this.f78746g.stop();
            } catch (Exception e16) {
                f(e16, "stop media player error", new Object[0]);
            }
            ((t0) t0.f344539d).g(new t71.f(this, this.f78746g));
            this.f78746g = null;
        }
    }

    public void k(double d16) {
        e eVar = this.f78746g;
        if (eVar != null) {
            eVar.seekTo((int) d16);
            this.f78750n = true;
            d("seek to time: " + d16 + " curr pos : " + this.f78746g.getCurrentPosition(), new Object[0]);
        }
    }

    public boolean l() {
        if (this.f78745f == null) {
            g("it surface not ready, do not start", new Object[0]);
            this.H = true;
            this.f78750n = true;
            return false;
        }
        long jI1 = this.f78756t;
        if (jI1 == 0) {
            jI1 = x8.i1();
        }
        this.f78756t = jI1;
        e("start %d mIsPrepared %b pauseWhenUpdated %b mediaPlayer %s", Long.valueOf(jI1), Boolean.valueOf(this.f78747h), Boolean.valueOf(this.I), this.f78746g);
        e eVar = this.f78746g;
        if (eVar != null && this.f78747h) {
            if (this.I) {
                this.I = false;
                setMute(this.L);
            }
            this.f78746g.start();
            this.f78750n = true;
            return true;
        }
        if (eVar != null || !this.f78747h) {
            this.f78750n = true;
            return false;
        }
        this.f78750n = true;
        h();
        requestLayout();
        return true;
    }

    @Override // android.view.View
    public void onMeasure(int i16, int i17) {
        if (this.f78748i == 0 || this.f78749m == 0) {
            setMeasuredDimension(1, 1);
            return;
        }
        int defaultSize = View.getDefaultSize(1, i16);
        int defaultSize2 = View.getDefaultSize(1, i17);
        int i18 = this.f78748i;
        int i19 = this.f78749m;
        f0 f0Var = this.N;
        if (f0Var.f361964c != defaultSize || f0Var.f361965d != defaultSize2 || f0Var.f361966e != i18 || f0Var.f361967f != i19) {
            f0Var.f361964c = defaultSize;
            f0Var.f361965d = defaultSize2;
            f0Var.f361966e = i18;
            f0Var.f361967f = i19;
            float f16 = (i18 * 1.0f) / i19;
            float f17 = defaultSize;
            float f18 = defaultSize2;
            float f19 = (1.0f * f17) / f18;
            m1 m1Var = f0Var.f361963b;
            if (m1Var == m1.DEFAULT) {
                f0Var.a(f16, f19);
            } else if (m1Var == m1.CONTAIN) {
                if (defaultSize < defaultSize2) {
                    int i26 = (int) (f17 / f16);
                    f0Var.f361969h = i26;
                    f0Var.f361968g = defaultSize;
                    if (i26 > defaultSize2) {
                        f0Var.f361968g = (int) (f18 * f16);
                        f0Var.f361969h = defaultSize2;
                    }
                } else {
                    int i27 = (int) (f18 * f16);
                    f0Var.f361968g = i27;
                    f0Var.f361969h = defaultSize2;
                    if (i27 > defaultSize) {
                        f0Var.f361969h = (int) (f17 / f16);
                        f0Var.f361968g = defaultSize;
                    }
                }
            } else if (m1Var == m1.FILL) {
                f0Var.f361969h = defaultSize2;
                f0Var.f361968g = defaultSize;
            } else if (m1Var != m1.COVER) {
                f0Var.a(f16, f19);
            } else if (defaultSize > defaultSize2) {
                int i28 = (int) (f17 / f16);
                f0Var.f361969h = i28;
                f0Var.f361968g = defaultSize;
                if (i28 < defaultSize2) {
                    f0Var.f361968g = (int) (f18 * f16);
                    f0Var.f361969h = defaultSize2;
                }
            } else {
                int i29 = (int) (f18 * f16);
                f0Var.f361968g = i29;
                f0Var.f361969h = defaultSize2;
                if (i29 < defaultSize) {
                    f0Var.f361969h = (int) (f17 / f16);
                    f0Var.f361968g = defaultSize;
                }
            }
        }
        setMeasuredDimension(f0Var.f361968g, f0Var.f361969h);
    }

    public void setForceScaleFullScreen(boolean z16) {
        this.N.f361962a = z16;
    }

    public void setLoop(boolean z16) {
        e eVar = this.f78746g;
        if (eVar != null) {
            eVar.a(z16);
        }
        this.f78759w = true;
    }

    @Override // t71.e0
    public void setMinBufferDuration(long j16) {
        e("set minBufferDuration %d", Long.valueOf(j16));
        this.M = j16;
        e eVar = this.f78746g;
        if (eVar != null) {
            eVar.setMinBufferDuration(j16);
        }
    }

    @Override // t71.e0
    public void setMute(boolean z16) {
        e("set mute %b", Boolean.valueOf(z16));
        this.L = z16;
        e eVar = this.f78746g;
        if (eVar != null) {
            if (z16) {
                eVar.c(0.0f, 0.0f);
            } else {
                eVar.c(1.0f, 1.0f);
            }
        }
    }

    @Override // t71.e0
    public void setOnInfoCallback(a0 a0Var) {
        this.f78754r = a0Var;
    }

    @Override // t71.e0
    public void setOnSeekCompleteCallback(b0 b0Var) {
        this.f78753q = b0Var;
    }

    @Override // t71.e0
    public void setOnSurfaceCallback(c0 c0Var) {
        this.f78755s = c0Var;
    }

    @Override // t71.e0
    public void setOneTimeVideoTextureUpdateCallback(d0 d0Var) {
        this.f78752p = d0Var;
    }

    public void setPlayProgressCallback(boolean z16) {
    }

    public void setScaleType(m1 m1Var) {
        f0 f0Var = this.N;
        m2.j("MicroMsg.ViewSizeCache", "set scale type old[%s] new[%s]", f0Var.f361963b, m1Var);
        f0Var.f361963b = m1Var;
        f0Var.f361965d = 0;
        f0Var.f361964c = 0;
        f0Var.f361967f = 0;
        f0Var.f361966e = 0;
        f0Var.f361969h = 0;
        f0Var.f361968g = 0;
        requestLayout();
    }

    public void setThumb(Bitmap bitmap) {
    }

    @Override // t71.e0
    public void setVideoCallback(z zVar) {
        this.f78751o = zVar;
    }

    public void setVideoContext(s1 s1Var) {
        this.f78760x = s1Var;
    }

    @Override // t71.e0
    public void setVideoPath(String str) {
        this.f78743d = str;
        this.f78750n = false;
        h();
        requestLayout();
    }

    public AbstractVideoTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f78745f = null;
        this.f78746g = null;
        this.f78756t = 0L;
        this.f78757u = 0L;
        this.f78758v = 0;
        this.f78759w = false;
        this.f78760x = null;
        this.f78761y = new t71.j(this);
        this.f78762z = new k(this);
        this.A = new t71.l(this);
        this.B = new t71.m(this);
        this.C = new t71.n(this);
        this.D = new a(this);
        this.E = new b(this);
        this.F = new c(this);
        this.G = 0L;
        this.H = false;
        this.I = false;
        this.f78742J = false;
        d dVar = new d(this);
        this.K = dVar;
        this.L = false;
        this.M = 10000L;
        this.N = new f0();
        this.P = -1.0f;
        this.f78748i = 0;
        this.f78749m = 0;
        setSurfaceTextureListener(dVar);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }
}
