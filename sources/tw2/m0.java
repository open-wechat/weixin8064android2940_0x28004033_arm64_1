package tw2;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.HandlerThread;
import android.os.Process;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public final class m0 implements hn0.r {

    /* renamed from: d, reason: collision with root package name */
    public final HandlerThread f367498d;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f367499e;

    /* renamed from: f, reason: collision with root package name */
    public um0.h f367500f;

    /* renamed from: g, reason: collision with root package name */
    public final n0 f367501g;

    /* renamed from: h, reason: collision with root package name */
    public final in0.h f367502h;

    /* renamed from: i, reason: collision with root package name */
    public int f367503i;

    /* renamed from: m, reason: collision with root package name */
    public int f367504m;

    /* renamed from: n, reason: collision with root package name */
    public EGLSurface f367505n;

    /* renamed from: o, reason: collision with root package name */
    public w f367506o;

    /* renamed from: p, reason: collision with root package name */
    public long f367507p;

    /* renamed from: q, reason: collision with root package name */
    public long f367508q;

    /* renamed from: r, reason: collision with root package name */
    public Surface f367509r;

    /* renamed from: s, reason: collision with root package name */
    public di5.a f367510s;

    /* renamed from: t, reason: collision with root package name */
    public final h0 f367511t;

    public m0() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("GameLiveRenderThread", 10);
        this.f367498d = handlerThreadA;
        this.f367501g = new n0();
        this.f367502h = new in0.h(this);
        handlerThreadA.start();
        this.f367499e = new q3(handlerThreadA.getLooper());
        t(new d0(this));
        m2.j("MicroMsg.GameLiveRenderManager", "resume", null);
        t(new k0(this));
        this.f367511t = new h0(this);
    }

    public static final void a(m0 m0Var) {
        if (m0Var.f367505n != null) {
            EGLDisplay eGLDisplay = m0Var.c().f374256a;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroySurface(m0Var.c().f374256a, m0Var.f367505n);
        }
    }

    public static final void b(m0 m0Var, int i16) throws SecurityException, IllegalArgumentException {
        m0Var.getClass();
        int iMyTid = Process.myTid();
        if (iMyTid > 0) {
            try {
                Process.setThreadPriority(iMyTid, i16);
            } catch (Exception e16) {
                m2.n("MicroMsg.GameLiveRenderManager", e16, "setThreadPriority priority=%d tid=%d", Integer.valueOf(i16), Integer.valueOf(iMyTid));
            }
        }
    }

    public final um0.h c() {
        um0.h hVar = this.f367500f;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.o.o("eglEnvironment");
        throw null;
    }

    @Override // hn0.r
    public void requestRender() {
        t(new j0(this));
    }

    @Override // hn0.r
    public void t(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        this.f367499e.post(new Runnable(r16) { // from class: tw2.l0

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f367497d;

            {
                kotlin.jvm.internal.o.g(r16, "function");
                this.f367497d = r16;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f367497d.invoke();
            }
        });
    }
}
