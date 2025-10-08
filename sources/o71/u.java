package o71;

import android.content.Context;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import rd5.t0;
import t8.q0;
import t8.r0;

/* loaded from: classes15.dex */
public class u implements c8.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f317044d;

    public u(x xVar, k kVar) {
        this.f317044d = xVar;
    }

    @Override // c8.z
    public void b(boolean z16) {
        x xVar = this.f317044d;
        xVar.A.getClass();
        if (z16) {
            xVar.S(true);
        }
    }

    @Override // c8.z
    public void i(c8.l0 l0Var, Object obj) {
        this.f317044d.A.i(l0Var, obj);
    }

    @Override // c8.z
    public void k(q0 q0Var, g9.n nVar) {
        this.f317044d.A.k(q0Var, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c8.z
    public void m(c8.e eVar) {
        String string;
        x xVar = this.f317044d;
        xVar.A.m(eVar);
        if (xVar.J()) {
            xVar.S(false);
        }
        int i16 = -4999;
        if (eVar != 0) {
            Throwable cause = eVar.getCause();
            if (cause != null) {
                if (cause instanceof h9.y) {
                    if (cause.toString().contains("Unable to connect")) {
                        Context context = xVar.f317048q;
                        q71.a aVar = z.f317062a;
                        boolean zS = w4.s(context);
                        m2.n("MicroMsg.SameLayer.ExoMediaPlayer", cause, "ExoPlaybackException hasNetwork=" + zS, new Object[0]);
                        if (zS) {
                            xVar.D(-4000, -3);
                            return;
                        } else {
                            xVar.D(-4000, -2);
                            return;
                        }
                    }
                    if (cause instanceof h9.z) {
                        String string2 = cause.toString();
                        if (string2.contains("403")) {
                            xVar.D(-4000, -10);
                            return;
                        }
                        if (string2.contains("404")) {
                            xVar.D(-4000, -11);
                            return;
                        }
                        if (string2.contains("500")) {
                            xVar.D(-4000, -12);
                            return;
                        } else if (string2.contains("502")) {
                            xVar.D(-4000, -13);
                            return;
                        } else {
                            xVar.D(-4000, -30);
                            return;
                        }
                    }
                    i16 = -4000;
                } else {
                    if (cause instanceof r0) {
                        o oVar = new o(this);
                        q71.a aVar2 = z.f317062a;
                        if (x3.e()) {
                            ((t0) t0.f344539d).g(new y(oVar, 0, null, 10));
                        } else {
                            oVar.apply(z.b(0, null, 10));
                        }
                        xVar.D(TXLiteAVCode.ERR_BGM_OPEN_FAILED, -1);
                        return;
                    }
                    if (cause instanceof IllegalStateException) {
                        p pVar = new p(this);
                        q71.a aVar3 = z.f317062a;
                        if (x3.e()) {
                            ((t0) t0.f344539d).g(new y(pVar, 0, null, 10));
                        } else {
                            pVar.apply(z.b(0, null, 10));
                        }
                        xVar.D(TXLiteAVCode.ERR_BGM_DECODE_FAILED, -1);
                        return;
                    }
                    if (cause instanceof o8.b) {
                        StringBuilder sb6 = new StringBuilder("onPlayError, error: ");
                        q71.a aVar4 = z.f317062a;
                        if (eVar instanceof o8.b) {
                            o8.b bVar = (o8.b) eVar;
                            string = "DecoderInitializationException{message='" + bVar.getLocalizedMessage() + "', mimeType='" + bVar.f317261d + "', secureDecoderRequired=" + bVar.f317262e + ", decoderName='" + bVar.f317263f + "', diagnosticInfo='" + bVar.f317264g + "'}";
                        } else {
                            string = eVar.toString();
                        }
                        sb6.append(string);
                        m2.s("MicroMsg.SameLayer.ExoMediaPlayer", sb6.toString(), null);
                        q qVar = new q(this);
                        if (x3.e()) {
                            ((t0) t0.f344539d).g(new y(qVar, 0, null, 10));
                        } else {
                            qVar.apply(z.b(0, null, 10));
                        }
                        xVar.D(TXLiteAVCode.ERR_BGM_OVER_LIMIT, -1);
                        return;
                    }
                    if (cause instanceof h9.h0) {
                        r rVar = new r(this);
                        q71.a aVar5 = z.f317062a;
                        if (x3.e()) {
                            ((t0) t0.f344539d).g(new y(rVar, 0, null, 10));
                        } else {
                            rVar.apply(z.b(0, null, 10));
                        }
                        xVar.D(TXLiteAVCode.ERR_BGM_INVALID_OPERATION, -1);
                        return;
                    }
                }
            }
            if (1 == eVar.f20498d) {
                s sVar = new s(this);
                q71.a aVar6 = z.f317062a;
                if (x3.e()) {
                    ((t0) t0.f344539d).g(new y(sVar, 0, null, 10));
                } else {
                    sVar.apply(z.b(0, null, 10));
                }
                xVar.D(TXLiteAVCode.ERR_BGM_INVALID_PATH, -1);
                return;
            }
        }
        t tVar = new t(this);
        q71.a aVar7 = z.f317062a;
        if (x3.e()) {
            ((t0) t0.f344539d).g(new y(tVar, 0, null, 30));
        } else {
            tVar.apply(z.b(0, null, 30));
        }
        xVar.D(i16, -1);
    }

    @Override // c8.z
    public void w(boolean z16, int i16) {
        this.f317044d.A.w(z16, i16);
        x xVar = this.f317044d;
        synchronized (xVar) {
            if (xVar.f317049r != null && !xVar.K) {
                c8.i iVar = xVar.f317049r;
                int i17 = ((c8.k) iVar).f20535k;
                boolean z17 = ((c8.k) iVar).f20533i;
                int iA = xVar.f317052u.a(z17, i17);
                if (iA != xVar.f317052u.f317046a[3]) {
                    m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "reportPlayerState, set new recent state [" + z17 + "," + i17 + "]", null);
                    xVar.f317052u.c(z17, i17);
                    if (iA == 3) {
                        xVar.S(true);
                    } else if (iA == 1 || iA == 4) {
                        xVar.S(false);
                    }
                    if (iA == xVar.f317052u.a(true, 4)) {
                        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "reportPlayerState, isSeeking: %b, loopingPlaySeek: %b", Boolean.valueOf(xVar.M.get()), Boolean.valueOf(xVar.f317047J));
                        if (xVar.M.getAndSet(false) && !xVar.f317047J) {
                            xVar.H();
                        }
                        if (xVar.I) {
                            m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "looping play start", null);
                            xVar.f317047J = true;
                            xVar.seekTo(0L);
                        } else {
                            xVar.f302952a = 6;
                            xVar.B();
                        }
                        return;
                    }
                    w wVar = xVar.f317052u;
                    if (!wVar.b(new int[]{wVar.a(false, 1), xVar.f317052u.a(false, 2), xVar.f317052u.a(false, 3)}, false) && (!xVar.X || i17 != 3)) {
                        if ((xVar.f317052u.b(new int[]{100, 2, 3}, true) | xVar.f317052u.b(new int[]{2, 100, 3}, true)) || xVar.f317052u.b(new int[]{100, 3, 2, 3}, true)) {
                            if (xVar.f317047J) {
                                xVar.f317047J = false;
                            } else {
                                xVar.H();
                            }
                            xVar.M.set(false);
                            return;
                        }
                        w wVar2 = xVar.f317052u;
                        if (wVar2.b(new int[]{wVar2.a(true, 3), xVar.f317052u.a(true, 2)}, false)) {
                            xVar.F(701, xVar.J() ? ((c8.k) xVar.f317049r).g() : 0);
                            return;
                        } else {
                            w wVar3 = xVar.f317052u;
                            if (wVar3.b(new int[]{wVar3.a(true, 2), xVar.f317052u.a(true, 3)}, false)) {
                                xVar.F(702, xVar.J() ? ((c8.k) xVar.f317049r).g() : 0);
                            }
                        }
                    }
                    xVar.f302952a = 2;
                    xVar.G();
                    xVar.X = false;
                }
            }
        }
    }

    @Override // c8.z
    public void x(int i16) {
        this.f317044d.A.getClass();
    }

    @Override // c8.z
    public void y(c8.y yVar) {
        this.f317044d.A.y(yVar);
    }

    @Override // c8.z
    public void z() {
        this.f317044d.A.getClass();
    }
}
