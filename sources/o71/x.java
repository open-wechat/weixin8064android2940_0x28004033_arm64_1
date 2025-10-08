package o71;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import c71.q1;
import c71.v1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareElfFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes15.dex */
public class x extends m71.a {
    public h A;
    public q71.e B;
    public Handler C;
    public HandlerThread D;
    public m71.v E;
    public int F;
    public int G;
    public int H;
    public boolean I;

    /* renamed from: J */
    public boolean f317047J;
    public volatile boolean K;
    public final AtomicBoolean L;
    public final AtomicBoolean M;
    public float N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public e8.f V;
    public e8.f W;
    public volatile boolean X;
    public volatile boolean Y;

    /* renamed from: q */
    public Context f317048q;

    /* renamed from: r */
    public c8.i f317049r;

    /* renamed from: s */
    public Surface f317050s;

    /* renamed from: t */
    public boolean f317051t;

    /* renamed from: u */
    public w f317052u;

    /* renamed from: v */
    public t8.f0 f317053v;

    /* renamed from: w */
    public String f317054w;

    /* renamed from: x */
    public List f317055x;

    /* renamed from: y */
    public c8.f f317056y;

    /* renamed from: z */
    public n f317057z;

    public x(Handler handler) {
        this(handler, 0, 0.75f, 10000, 25000, 15000, 30000, 2500, 5000);
    }

    @Override // m71.a
    public boolean D(int i16, int i17) {
        boolean zD = super.D(i16, i17);
        q1 q1VarN = N();
        if (q1VarN != null) {
            q1VarN.K4(this.f317054w);
        }
        this.Y = true;
        this.U = 0;
        return zD;
    }

    public final boolean J() {
        return this.f317049r != null;
    }

    public int K(Uri uri) {
        if (uri != null) {
            String string = uri.toString();
            if (string.contains(".m3u8") || string.contains(".m3u")) {
                return 2;
            }
        }
        return 3;
    }

    public h9.j L(Map map) {
        if (map == null && !v1.n().f19979e) {
            q1 q1VarN = N();
            h9.j jVarW3 = q1VarN != null ? q1VarN.W3() : null;
            if (jVarW3 != null) {
                m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "getDataSourceFactory, return customized data source factory", null);
                return jVarW3;
            }
        }
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "getDataSourceFactory, return default data source factory", null);
        return z.a(this.f317048q, map);
    }

    public g8.h M() {
        return new j();
    }

    public q1 N() {
        return (q1) bv4.n0.c(q1.class);
    }

    public final void O() {
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "iniMediaPlayer", null);
        q71.e eVar = new q71.e(z.f317062a, 0, this.O, this.P, 25000, this.N);
        this.B = eVar;
        g9.h hVar = new g9.h(eVar);
        this.A = new h(hVar);
        c8.c cVar = new c8.c(new h9.o(true, 65536), this.Q, this.R, this.S, this.T);
        ArrayList arrayList = (ArrayList) this.f317055x;
        c8.k kVar = new c8.k((c8.b0[]) arrayList.toArray(new c8.b0[arrayList.size()]), hVar, cVar);
        this.f317049r = kVar;
        kVar.f20529e.add(this.f317056y);
    }

    public void P() {
    }

    public void Q() {
    }

    public final void R(int i16, int i17, Object obj, boolean z16) {
        if (((ArrayList) this.f317055x).isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f317055x).iterator();
        while (it.hasNext()) {
            c8.b0 b0Var = (c8.b0) it.next();
            if (((c8.a) b0Var).f20478d == i16) {
                arrayList.add(new c8.h(b0Var, i17, obj));
            }
        }
        if (z16) {
            this.f317049r.f((c8.h[]) arrayList.toArray(new c8.h[arrayList.size()]));
        } else {
            this.f317049r.d((c8.h[]) arrayList.toArray(new c8.h[arrayList.size()]));
        }
    }

    public final void S(boolean z16) {
        if (!z16 || this.f302959h == null) {
            this.E.f302991a = false;
            return;
        }
        m71.v vVar = this.E;
        if (vVar.f302991a) {
            return;
        }
        vVar.f302991a = true;
        m71.v vVar2 = vVar.f302995e.f302990d;
        vVar2.f302993c.postDelayed(vVar2.f302995e, vVar2.f302992b);
    }

    @Override // m71.e
    public void a(boolean z16) {
        this.I = z16;
    }

    @Override // m71.e
    public void c(float f16, float f17) {
        R(1, 2, Float.valueOf(f16), false);
    }

    @Override // m71.e
    public boolean e(float f16) {
        if (!J()) {
            return false;
        }
        this.f317049r.a(new c8.y(f16, 1.0f));
        return true;
    }

    @Override // m71.e
    public int getCurrentPosition() {
        if (J()) {
            return (int) this.f317049r.getCurrentPosition();
        }
        return 0;
    }

    @Override // m71.e
    public int getDuration() {
        if (J()) {
            return (int) this.f317049r.getDuration();
        }
        return 0;
    }

    @Override // m71.e
    public int getPlayerType() {
        return 2;
    }

    @Override // m71.e
    public int getVideoHeight() {
        return this.G;
    }

    @Override // m71.e
    public int getVideoWidth() {
        return this.F;
    }

    @Override // m71.e
    public boolean isPlaying() {
        if (!J()) {
            return false;
        }
        int iR = this.f317049r.r();
        return (iR == 1 || iR == 2 || iR == 3) ? this.f317049r.c() : iR == 4 && this.I;
    }

    @Override // m71.e
    public m71.e k(Class cls) {
        x xVar = x.class.isAssignableFrom(cls) ? this : null;
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "castTo, playerClass: %s, playerImpl: %s", cls, xVar);
        return xVar;
    }

    @Override // m71.e
    public void m(String str, String str2) {
        u(str, str2, 0);
    }

    @Override // m71.a, m71.e
    public void n(double d16) {
        q71.e eVar = this.B;
        eVar.getClass();
        m2.j("MicroMsg.AdavanceTrackSelection", "set#preferredPeakBitRate, value: " + d16, null);
        eVar.f333564h = d16;
        Iterator it = eVar.f333563g.iterator();
        while (it.hasNext()) {
            ((q71.f) it.next()).f333572n = d16;
        }
    }

    @Override // m71.e
    public void pause() {
        if (J()) {
            ((c8.k) this.f317049r).e(false);
            this.f302952a = 3;
        }
    }

    @Override // m71.e
    public void prepareAsync() {
        if (this.f317053v == null) {
            m2.s("MicroMsg.SameLayer.ExoMediaPlayer", "prepareAsync, media source is null", null);
            return;
        }
        if (J()) {
            ((c8.k) this.f317049r).e(false);
            ((c8.k) this.f317049r).j(this.f317053v);
            this.X = true;
        }
    }

    @Override // m71.e
    public void release() {
        this.K = true;
        if (J()) {
            S(false);
            if (J()) {
                this.f317049r.release();
                this.f317049r.b(this.f317056y);
                this.f317049r = null;
            }
            this.F = 0;
            this.G = 0;
            this.H = 0;
        }
        HandlerThread handlerThread = this.D;
        if (handlerThread != null) {
            handlerThread.quit();
            this.D = null;
        }
        Surface surface = this.f317050s;
        if (surface != null) {
            if (this.f317051t) {
                surface.release();
            }
            this.f317050s = null;
        }
        this.f302954c = null;
        this.f302955d = null;
        this.f302956e = null;
        this.f302957f = null;
        this.f302958g = null;
        this.f302959h = null;
        this.f302960i = null;
        this.f302952a = -2;
        this.f302953b = true;
    }

    @Override // m71.e
    public void reset() {
        if (J()) {
            S(false);
            if (J()) {
                ((c8.k) this.f317049r).e(false);
                ((c8.k) this.f317049r).f20528d.f20590i.sendEmptyMessage(5);
            }
            this.I = false;
            this.H = 0;
            this.f317052u.f317046a = new int[]{1, 1, 1, 1};
            this.f302952a = 0;
        }
    }

    @Override // m71.e
    public void seekTo(long j16) {
        if (J()) {
            this.f317049r.seekTo(j16);
            w wVar = this.f317052u;
            wVar.c((wVar.f317046a[3] & ShareElfFile.SectionHeader.SHF_MASKPROC) != 0, 100);
            this.M.set(true);
        }
    }

    @Override // m71.e
    public void setDataSource(String str) {
        u(str, null, 0);
    }

    @Override // m71.e
    public void setMute(boolean z16) {
        if (J()) {
            if (z16) {
                c(0.0f, 0.0f);
            } else {
                c(1.0f, 1.0f);
            }
        }
    }

    @Override // m71.e
    public void setSurface(Surface surface) {
        if (J() && J()) {
            Surface surface2 = this.f317050s;
            if (surface2 == null || surface2 == surface || surface == null) {
                R(2, 1, surface, false);
            } else {
                if (this.f317051t) {
                    surface2.release();
                }
                R(2, 1, surface, true);
                long currentPosition = this.f317049r.getCurrentPosition();
                if (j9.d0.f278579a < 23) {
                    this.C.postDelayed(new l(this, currentPosition), 200L);
                }
            }
            this.f317050s = surface;
            this.f317051t = false;
        }
    }

    @Override // m71.e
    public void start() {
        if (J()) {
            if (this.f317049r.r() == 4) {
                this.f317049r.seekTo(0L);
            }
            this.f317049r.e(true);
            this.f302952a = 3;
            this.L.set(false);
        }
    }

    @Override // m71.e
    public void stop() {
        if (!J() || this.L.getAndSet(true)) {
            return;
        }
        ((c8.k) this.f317049r).e(false);
        ((c8.k) this.f317049r).f20528d.f20590i.sendEmptyMessage(5);
        this.f302952a = 5;
    }

    @Override // m71.e
    public void u(String str, String str2, int i16) {
        Uri uri = Uri.parse(str);
        int iK = 2 == i16 ? 2 : K(uri);
        t8.f0 kVar = null;
        Map mapSingletonMap = str2 != null ? Collections.singletonMap("Referer", str2) : null;
        if (iK == 2) {
            m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "buildMediaSource, type:HLS, url:%s", uri);
            kVar = new w8.k(uri, z.a(this.f317048q, mapSingletonMap), this.C, this.f317057z);
        } else if (iK != 3) {
            m2.e("MicroMsg.SameLayer.ExoMediaPlayer", "buildMediaSource, unsupported type:" + iK + ", url:" + uri, null);
        } else {
            m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "buildMediaSource, type:other, url:%s", uri);
            kVar = new t8.w(uri, L(mapSingletonMap), M(), this.C, this.f317057z);
        }
        this.f317053v = kVar;
        this.f317054w = str;
        this.U = 0;
        this.f302952a = 1;
    }

    @Override // m71.e
    public void v(String str, int i16) {
        u(str, null, i16);
    }

    public x(Handler handler, int i16, float f16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f317054w = null;
        this.L = new AtomicBoolean();
        this.M = new AtomicBoolean(false);
        this.N = 0.75f;
        this.O = 10000;
        this.P = 25000;
        this.Q = 15000;
        this.R = 30000;
        this.S = 2500;
        this.T = 5000;
        this.U = 0;
        this.V = null;
        this.W = null;
        this.X = false;
        this.Y = false;
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "ExoMediaPlayer, handler = %s, maxInitBitrate = %s, bandFraction = %s, minDur = %s, maxDur = %s, minBuffer = %s, maxBuffer = %s, bufferForPlaybackMs:%s, bufferForPlaybackAfterRebufferMs:%s", handler, Integer.valueOf(i16), Float.valueOf(f16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28));
        this.N = f16;
        this.O = i17;
        this.P = i18;
        this.Q = i19;
        this.R = i26;
        this.S = i27;
        this.T = i28;
        this.f317048q = a3.f181960a;
        this.f317052u = new w(null);
        if (handler != null) {
            this.C = handler;
        } else {
            int i29 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("ExoMediaPlayer_HandlerThread", 5);
            this.D = handlerThreadA;
            handlerThreadA.start();
            this.C = new Handler(this.D.getLooper());
        }
        this.f317056y = new u(this, null);
        this.f317057z = new n(this, null);
        m71.v vVar = new m71.v(this.C);
        this.E = vVar;
        vVar.f302992b = 1000;
        vVar.f302994d = new m(this, null);
        v vVar2 = new v(this, null);
        Context context = this.f317048q;
        Handler handler2 = this.C;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        o8.e eVar = o8.e.f317278a;
        arrayList2.add(new d8.b0(eVar, null, true, handler2, vVar2, d8.d.a(context), new d8.f[0]));
        arrayList.addAll(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new k9.i(context, eVar, 5000, null, false, handler2, vVar2, 50));
        arrayList.addAll(arrayList3);
        this.f317055x = arrayList;
        if (handler != null && handler.getLooper() == Looper.myLooper()) {
            O();
            return;
        }
        this.C.post(new k(this));
        synchronized (this) {
            while (this.f317049r == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
