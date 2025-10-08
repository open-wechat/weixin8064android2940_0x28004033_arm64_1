package h63;

import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import vn.i1;
import vn.k1;

/* loaded from: classes13.dex */
public class j {

    /* renamed from: a */
    public Looper f259370a;

    /* renamed from: b */
    public q3 f259371b;

    /* renamed from: c */
    public HandlerThread f259372c;

    /* renamed from: d */
    public final HandlerThread f259373d;

    /* renamed from: e */
    public final ee5.b f259374e;

    /* renamed from: f */
    public n f259375f;

    /* renamed from: g */
    public c f259376g;

    /* renamed from: h */
    public final n3 f259377h;

    public j(Looper looper, boolean z16, int i16) {
        i iVar = new i(this);
        this.f259377h = iVar;
        ee5.b bVarA = ee5.b.a("VideoPlayer:inner");
        this.f259374e = bVarA;
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("VideoPlayer:video", 10);
        this.f259372c = handlerThreadA;
        handlerThreadA.start();
        if (!z16) {
            HandlerThread handlerThreadA2 = wd5.f.a("VideoPlayer:audio", 10);
            this.f259373d = handlerThreadA2;
            m2.j("MicroMsg.VideoPlayer", "VideoPlayer init 4", null);
            handlerThreadA2.start();
        }
        this.f259370a = looper;
        q3 q3Var = new q3(this.f259370a, iVar);
        this.f259371b = q3Var;
        this.f259375f = new n(q3Var, bVarA, this.f259372c.getLooper(), this.f259373d.getLooper(), z16, i16);
    }

    public static void a(j jVar) {
        m2.j("MicroMsg.VideoPlayer", "%s clear now.", jVar.d());
        jVar.f259374e.f220771b.g();
        jVar.f259372c.quitSafely();
        HandlerThread handlerThread = jVar.f259373d;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        jVar.f259371b.removeMessages(1);
        jVar.f259371b.removeMessages(2);
        jVar.f259371b.removeMessages(3);
        jVar.f259371b.removeMessages(4);
        jVar.f259371b.removeMessages(5);
        jVar.f259372c = null;
        jVar.f259371b = null;
        jVar.f259370a = null;
        jVar.f259376g = null;
        jVar.f259375f = null;
    }

    public void b(Surface surface) {
        if (surface != null) {
            n nVar = this.f259375f;
            m2.j("MicroMsg.VideoPlayerImpl", "%s change surface[%d] ", nVar.a(), Integer.valueOf(surface.hashCode()));
            o oVar = nVar.f259396l;
            m2.j("MicroMsg.VideoTrackDataSource", "%s set out put surface", oVar.i());
            oVar.f259403w = surface;
            if (!eo.h.c(23)) {
                oVar.v();
                return;
            }
            try {
                i1 i1Var = oVar.f259362o;
                if (i1Var != null) {
                    Surface surface2 = oVar.f259403w;
                    try {
                        k1.a(81);
                        i1Var.f384831a.setOutputSurface(surface2);
                        k1.a(82);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.MediaCodecProxy", e16, "MediaCodecProxy setOutputSurface", new Object[0]);
                        i1.u(34, e16, i1Var.f384832b);
                        throw e16;
                    }
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.VideoTrackDataSource", e17, "%s change surface23 error [%s]", oVar.i(), e17.toString());
                oVar.v();
            }
        }
    }

    public int c() {
        g gVar;
        n nVar = this.f259375f;
        int iMax = 0;
        if (nVar != null && (gVar = nVar.f259393i) != null) {
            iMax = (int) (gVar.f259337e / 1000);
            int i16 = (int) gVar.f259335c;
            if (i16 != -1) {
                iMax = Math.max(iMax, i16);
            }
            long j16 = iMax;
            long j17 = gVar.f259338f / 1000;
            if (j16 < j17) {
                iMax = (int) j17;
            }
            if (iMax != nVar.f259399o) {
                m2.j("MicroMsg.VideoPlayerImpl", "%s get curr play ms %d time[%d %d]", nVar.a(), Integer.valueOf(iMax), Long.valueOf(gVar.f259337e), Long.valueOf(gVar.f259338f));
            }
            nVar.f259399o = iMax;
        }
        return iMax;
    }

    public String d() {
        n nVar = this.f259375f;
        return nVar != null ? nVar.a() : "has no player!";
    }

    public boolean e() {
        n nVar = this.f259375f;
        if (nVar == null) {
            return false;
        }
        int i16 = nVar.f259394j;
        return i16 == 3 || i16 == 5 || i16 == 6;
    }

    public void f() {
        if (m2.g() >= 1) {
            d();
            int i16 = this.f259375f.f259394j;
            boolean z16 = x8.f182599a;
        }
        n nVar = this.f259375f;
        int i17 = nVar.f259394j;
        if (!(i17 == 6)) {
            if (!(i17 == 5)) {
                nVar.d(4);
                q3 q3Var = nVar.f259386b;
                q3Var.removeMessages(4);
                q3Var.obtainMessage(4).sendToTarget();
                if (nVar.f259398n != null) {
                    q3 q3Var2 = nVar.f259387c;
                    q3Var2.removeMessages(4);
                    q3Var2.obtainMessage(4).sendToTarget();
                    return;
                }
                return;
            }
        }
        m2.s("MicroMsg.VideoPlayer", "%s it seek now, do not response pause event.", d());
    }

    public boolean g() {
        n nVar = this.f259375f;
        m2.j("MicroMsg.VideoPlayerImpl", "%s player start to prepare ", nVar.a());
        nVar.f259386b.obtainMessage(1).sendToTarget();
        if (nVar.f259398n != null) {
            nVar.f259387c.obtainMessage(1).sendToTarget();
        }
        return true;
    }

    public void h() {
        try {
            n nVar = this.f259375f;
            nVar.d(9);
            q3 q3Var = nVar.f259388d;
            q3Var.removeMessages(2);
            q3Var.removeMessages(9);
            q3 q3Var2 = nVar.f259386b;
            q3Var2.removeMessages(1);
            q3Var2.removeMessages(2);
            q3Var2.removeMessages(3);
            q3Var2.removeMessages(4);
            q3Var2.removeMessages(6);
            q3Var2.removeCallbacksAndMessages(null);
            int i16 = qy1.d.g().i("clicfg_video_player_release_direct_releasedecoder", 0, true, true);
            o oVar = nVar.f259396l;
            if (i16 == 1) {
                m2.j("MicroMsg.VideoPlayerImpl", "%s release directly release videoTrack decoder", nVar.a());
                try {
                    oVar.t(9);
                    m2.j("MicroMsg.VideoTrackDataSource", "%s isConfigureSurface [%b]", oVar.i(), Boolean.valueOf(oVar.f259404x));
                    if (oVar.f259404x && eo.h.b(19)) {
                        oVar.p();
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.VideoPlayerImpl", e16, "%s release error %s", nVar.a(), e16.toString());
                }
            } else {
                m2.j("MicroMsg.VideoPlayerImpl", "%s release post to handler thread release videoTrack decoder", nVar.a());
                oVar.t(9);
            }
            q3Var2.removeMessages(7);
            q3Var2.obtainMessage(7).sendToTarget();
            q3 q3Var3 = nVar.f259387c;
            if (q3Var3 != null) {
                q3Var3.removeMessages(1);
                q3Var3.removeMessages(2);
                q3Var3.removeMessages(3);
                q3Var3.removeMessages(4);
                q3Var3.removeMessages(6);
                q3Var3.removeMessages(7);
                q3Var3.obtainMessage(7).sendToTarget();
            }
            g gVar = nVar.f259393i;
            gVar.f259333a = 0L;
            gVar.f259334b = 0L;
            gVar.f259335c = -1L;
            gVar.f259336d = 0L;
            gVar.f259337e = 0L;
            gVar.f259338f = 0L;
        } catch (Exception unused) {
        }
    }

    public void i(int i16, boolean z16) {
        n nVar = this.f259375f;
        m2.j("MicroMsg.VideoPlayerImpl", "%s seek to [%d] is precision[%b]", nVar.a(), Integer.valueOf(i16), Boolean.valueOf(z16));
        m2.m("MicroMsg.VideoPlayerImpl", "seek stack", new Object[0]);
        if (nVar.f259394j < 2) {
            m2.s("MicroMsg.VideoPlayerImpl", "%s player is not ready[%d], how to seek[%d]?", nVar.a(), Integer.valueOf(nVar.f259394j), Integer.valueOf(i16));
            return;
        }
        nVar.f259396l.l();
        q3 q3Var = nVar.f259386b;
        q3Var.removeMessages(4);
        a aVar = nVar.f259398n;
        if (aVar != null) {
            aVar.l();
            nVar.f259387c.removeMessages(4);
        }
        if (i16 < nVar.f259390f) {
            q3Var.obtainMessage(8).sendToTarget();
            q3Var.obtainMessage(5, new int[]{i16, z16 ? 1 : 0}).sendToTarget();
        } else {
            m2.j("MicroMsg.VideoPlayerImpl", "seekTo %d, duration %d ", Integer.valueOf(i16), Long.valueOf(nVar.f259390f));
            nVar.d(6);
            nVar.f259388d.obtainMessage(9).sendToTarget();
        }
    }

    public void j(boolean z16) {
        g gVar;
        n nVar = this.f259375f;
        if (nVar == null || (gVar = nVar.f259393i) == null) {
            return;
        }
        m2.j("MicroMsg.VideoPlayerImpl", "%s set is online video type [%b]", nVar.a(), Boolean.valueOf(z16));
        gVar.f259342j = z16;
    }

    public void k(boolean z16) {
        try {
            n nVar = this.f259375f;
            if (nVar == null || nVar.f259398n == null) {
                return;
            }
            m2.j("MicroMsg.VideoPlayerImpl", "%s play set mute[%b]", nVar.a(), Boolean.valueOf(z16));
            nVar.f259398n.x(z16);
        } catch (Exception unused) {
        }
    }

    public void l(boolean z16) {
        n nVar = this.f259375f;
        if (nVar != null) {
            m2.j("MicroMsg.VideoPlayerImpl", "%s setNeedResetExtractor [%b]", nVar.a(), Boolean.valueOf(z16));
            g gVar = nVar.f259393i;
            if (gVar != null) {
                gVar.f259341i = z16;
            }
        }
    }

    public void m(String str) {
        m2.j("MicroMsg.VideoPlayer", "%s video player set path %s", d(), str);
        n nVar = this.f259375f;
        m2.j("MicroMsg.VideoPlayerImpl", "%s set path %s", nVar.a(), str);
        nVar.f259396l.f259351d = str;
        a aVar = nVar.f259398n;
        if (aVar != null) {
            aVar.f259351d = str;
        }
    }

    public void n() {
        if (m2.g() >= 1) {
            d();
            int i16 = this.f259375f.f259394j;
            boolean z16 = x8.f182599a;
        }
        n nVar = this.f259375f;
        int i17 = nVar.f259394j;
        if (!(i17 == 6)) {
            if (!(i17 == 5)) {
                nVar.d(3);
                q3 q3Var = nVar.f259386b;
                q3Var.removeMessages(3);
                q3Var.obtainMessage(3).sendToTarget();
                if (nVar.f259398n != null) {
                    q3 q3Var2 = nVar.f259387c;
                    q3Var2.removeMessages(3);
                    q3Var2.obtainMessage(3).sendToTarget();
                    return;
                }
                return;
            }
        }
        m2.s("MicroMsg.VideoPlayer", "%s it seek now, do not response start event.", d());
    }

    public void o() {
        this.f259375f.d(8);
    }
}
