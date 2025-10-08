package j63;

import ah0.v;
import android.os.Looper;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public abstract class c implements o {

    /* renamed from: e, reason: collision with root package name */
    public k f277632e;

    /* renamed from: f, reason: collision with root package name */
    public h f277633f;

    /* renamed from: g, reason: collision with root package name */
    public e f277634g;

    /* renamed from: h, reason: collision with root package name */
    public d f277635h;

    /* renamed from: i, reason: collision with root package name */
    public l f277636i;

    /* renamed from: m, reason: collision with root package name */
    public n f277637m;

    /* renamed from: n, reason: collision with root package name */
    public g f277638n;

    /* renamed from: o, reason: collision with root package name */
    public m f277639o;

    /* renamed from: p, reason: collision with root package name */
    public i f277640p;

    /* renamed from: q, reason: collision with root package name */
    public j f277641q;

    /* renamed from: r, reason: collision with root package name */
    public f f277642r;

    /* renamed from: t, reason: collision with root package name */
    public e4 f277644t;

    /* renamed from: s, reason: collision with root package name */
    public final String f277643s = "MMPlayer." + hashCode();

    /* renamed from: d, reason: collision with root package name */
    public p f277631d = new q();

    /* renamed from: u, reason: collision with root package name */
    public int f277645u = 1;

    private final String r() {
        p pVar = this.f277631d;
        if (pVar != null) {
            return ((q) pVar).f(this.f277643s);
        }
        kotlin.jvm.internal.o.o("onePlayContext");
        throw null;
    }

    public final void A(o mp5, int i16, int i17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(r(), "notifyOnStateChange mp:" + mp5 + " preState:" + i16 + " curState:" + i17, null);
        m mVar = this.f277639o;
        if (mVar != null) {
            mVar.g(mp5, i16, i17);
        }
    }

    public final void B(int i16, int i17) {
        m2.j(r(), "notifyOnVideoSizeChanged width:" + i16 + " height:" + i17, null);
        n nVar = this.f277637m;
        if (nVar != null) {
            nVar.f(this, i16, i17);
        }
    }

    public final void b(int i16, String invokeSource) {
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        if (i16 == 4 && this.f277645u != 3) {
            m2.s(r(), "changePlayerState from:" + this.f277645u + " to:" + i16 + " return for error state.", null);
            return;
        }
        m2.j(r(), invokeSource + " changeState from " + this.f277645u + " to " + i16, null);
        int i17 = this.f277645u;
        this.f277645u = i16;
        p pVar = this.f277631d;
        if (pVar == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        ((q) pVar).f277648c = i16;
        if (i17 != i16) {
            A(this, i17, i16);
        }
    }

    @Override // j63.o
    public void d(p onePlayContext) {
        kotlin.jvm.internal.o.g(onePlayContext, "onePlayContext");
        this.f277631d = onePlayContext;
    }

    @Override // j63.o
    public void e(e listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnCompletionListener listener:" + listener, null);
        this.f277634g = listener;
    }

    @Override // j63.o
    public void f(l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnSeekCompleteListener listener:" + listener, null);
        this.f277636i = listener;
    }

    @Override // j63.o
    public void g(n listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnVideoSizeChangedListener listener:" + listener, null);
        this.f277637m = listener;
    }

    @Override // j63.o
    public int getState() {
        return this.f277645u;
    }

    @Override // j63.o
    public String getTag() {
        return r();
    }

    @Override // j63.o
    public void h(k listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnPreparedListener listener:" + listener, null);
        this.f277632e = listener;
    }

    @Override // j63.o
    public void i(i listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnInfoListener listener:" + listener, null);
        this.f277640p = listener;
    }

    @Override // j63.o
    public void j(m listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnStateChangeListener listener:" + listener, null);
        this.f277639o = listener;
    }

    @Override // j63.o
    public void k(f listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnDownloaderListener listener:" + listener, null);
        this.f277642r = listener;
    }

    @Override // j63.o
    public void l(d listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnBufferingListener listener:" + listener, null);
        this.f277635h = listener;
    }

    @Override // j63.o
    public void n(j listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnPlayProgressMsListener listener:" + listener, null);
        this.f277641q = listener;
    }

    @Override // j63.o
    public void o(g listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnErrorListener listener:" + listener, null);
        this.f277638n = listener;
    }

    @Override // j63.o
    public void pause() {
        m2.j(r(), "pause", null);
        b(6, "pause");
    }

    @Override // j63.o
    public void prepareAsync() {
        m2.j(r(), "prepareAsync", null);
        b(3, "prepareAsync");
    }

    @Override // j63.o
    public void q(h listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        m2.j(r(), "setOnFirstFrameRenderStartListener listener:" + listener, null);
        this.f277633f = listener;
    }

    @Override // j63.o
    public void release() {
        m2.j(r(), "release", null);
        b(11, "release");
    }

    @Override // j63.o
    public void reset() {
        m2.j(r(), "reset", null);
        b(1, "reset");
    }

    public final void s() {
        m2.j(r(), "notifyOnBufferingEnd", null);
        d dVar = this.f277635h;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    @Override // j63.o
    public void seekTo(long j16) {
        m2.j(r(), "seekTo msec:" + j16, null);
    }

    @Override // j63.o
    public void setSurface(Surface surface) {
        m2.j(r(), "setSurface surface:" + surface, null);
    }

    @Override // j63.o
    public void start() {
        e4 e4Var;
        m2.j(r(), "start", null);
        m2.j(r(), "startProgressTimer", null);
        boolean z16 = false;
        if (this.f277644t == null) {
            e4 e4Var2 = new e4(Looper.getMainLooper(), (d4) new a(this), true);
            this.f277644t = e4Var2;
            e4Var2.setLogging(false);
        }
        e4 e4Var3 = this.f277644t;
        if (e4Var3 != null && e4Var3.e()) {
            z16 = true;
        }
        if (z16 && (e4Var = this.f277644t) != null) {
            e4Var.c(0L, 20L);
        }
        b(5, "start");
    }

    @Override // j63.o
    public void stop() {
        m2.j(r(), "stop", null);
        m2.j(r(), "stopProgressTimer :" + this.f277644t, null);
        k63.a aVar = (k63.a) this;
        v.V(new b(this, aVar.getCurrentPositionMs(), aVar.getDurationMs()));
        e4 e4Var = this.f277644t;
        if (e4Var != null) {
            e4Var.d();
        }
        this.f277644t = null;
        b(8, "stop");
    }

    public final void t() {
        m2.j(r(), "notifyOnBufferingStart", null);
        d dVar = this.f277635h;
        if (dVar != null) {
            dVar.b(this);
        }
    }

    public final void u() {
        m2.j(r(), "notifyOnCompletion", null);
        b(7, "notifyOnCompletion");
        e eVar = this.f277634g;
        if (eVar != null) {
            eVar.i(this);
        }
    }

    public final void v(int i16, int i17) {
        m2.j(r(), "notifyOnError errorType:" + i16 + " errorCode:" + i17, null);
        b(10, "notifyOnError");
        g gVar = this.f277638n;
        kotlin.jvm.internal.o.d(gVar);
        gVar.j(this, i16, i17);
    }

    public final void w() {
        m2.j(r(), "notifyOnFirstFrameRenderStartListener", null);
        h hVar = this.f277633f;
        if (hVar != null) {
            hVar.e(this);
        }
    }

    public final void x(o mp5, int i16, long j16, long j17, Object obj) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        m2.j(r(), "notifyOnInfo mp:" + mp5 + " what:" + i16 + " arg1:" + j16 + " arg2:" + j17 + " extraObject:" + obj, null);
        i iVar = this.f277640p;
        if (iVar != null) {
            iVar.c(mp5, i16, j16, j17, obj);
        }
    }

    public final void y(s mediaInfo) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        m2.j(r(), "notifyOnPrepared", null);
        b(4, "notifyOnPrepared");
        k kVar = this.f277632e;
        if (kVar != null) {
            kVar.h(this, mediaInfo);
        }
    }

    public final void z() {
        m2.j(r(), "notifyOnSeekComplete", null);
        l lVar = this.f277636i;
        if (lVar != null) {
            lVar.k(this);
        }
    }
}
