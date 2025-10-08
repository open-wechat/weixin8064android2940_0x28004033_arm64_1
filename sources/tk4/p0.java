package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f365270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f365271f;

    public p0(z0 z0Var, int i16, int i17) {
        this.f365269d = z0Var;
        this.f365270e = i16;
        this.f365271f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q qVar;
        z0 z0Var = this.f365269d;
        int i16 = this.f365270e;
        int i17 = this.f365271f;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerInfo, mp released", null);
            return;
        }
        m2.j(z0Var.x(), "onInfo, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        boolean z16 = false;
        if (i16 == 701) {
            m71.e eVar = z0Var.f365315n;
            z0Var.f365320r = eVar != null && eVar.isPlaying();
            m2.j(z0Var.x(), "onInfo, buffering start, isPlayingBeforeBuffering:%b", Boolean.valueOf(z0Var.f365320r));
            if (z0Var.J() && (qVar = z0Var.U) != null) {
                qVar.g();
            }
            q qVar2 = z0Var.U;
            if (qVar2 != null) {
                String str = qVar2.f365272a;
                m2.j(str, "onWaitingBufferReadyReport", null);
                try {
                    qVar2.d("WaitingBufferReady", null);
                } catch (JSONException e16) {
                    m2.e(str, "onWaitingBufferReadyReport fail", e16);
                }
            }
            a1 a1Var = z0Var.X.f365230a;
            if (a1Var.f365221i <= 0) {
                a1Var.f365219g++;
                boolean z17 = x8.f182599a;
                a1Var.f365221i = System.currentTimeMillis();
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1379L, 30L, 1L, false);
            }
        } else if (i16 == 702) {
            m71.e eVar2 = z0Var.f365315n;
            boolean z18 = eVar2 != null && eVar2.isPlaying();
            m2.j(z0Var.x(), "onInfo, buffering end, isPlayingBeforeBuffering:%b, isCurrentPlaying:%b", Boolean.valueOf(z0Var.f365320r), Boolean.valueOf(z18));
            if (z0Var.f365320r) {
                z0Var.f365320r = false;
                if (z18 && z0Var.J()) {
                    m2.j(z0Var.x(), "onInfo, buffering end, notify video play", null);
                    q qVar3 = z0Var.U;
                    if (qVar3 != null) {
                        qVar3.f(false);
                    }
                    q qVar4 = z0Var.U;
                    if (qVar4 != null) {
                        String str2 = qVar4.f365272a;
                        m2.j(str2, "onBufferReadyReport", null);
                        try {
                            qVar4.d("BufferReady", null);
                        } catch (JSONException e17) {
                            m2.e(str2, "onBufferReadyReport fail", e17);
                        }
                    }
                }
            } else if (!z18 && z0Var.J()) {
                m2.j(z0Var.x(), "onInfo, buffering end, notify video pause", null);
                q qVar5 = z0Var.U;
                if (qVar5 != null) {
                    qVar5.e(false);
                }
                q qVar6 = z0Var.U;
                if (qVar6 != null) {
                    String str3 = qVar6.f365272a;
                    m2.j(str3, "onBufferReadyReport", null);
                    try {
                        qVar6.d("BufferReady", null);
                    } catch (JSONException e18) {
                        m2.e(str3, "onBufferReadyReport fail", e18);
                    }
                }
            }
            a1 a1Var2 = z0Var.X.f365230a;
            if (a1Var2.f365222j <= 0 && a1Var2.f365221i > 0) {
                boolean z19 = x8.f182599a;
                a1Var2.f365222j = System.currentTimeMillis();
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(1379L, 31L, 1L, false);
                long j16 = a1Var2.f365222j - a1Var2.f365221i;
                a1Var2.f365220h += j16;
                g0Var.idkeyStat(1379L, 32L, j16, false);
                m2.j("MicroMsg.WebViewVideoProfileReport", "onMediaPlayerVideoBufferEnd, bufferTime:%s", Long.valueOf(j16));
            }
            a1Var2.f365221i = 0L;
            a1Var2.f365222j = 0L;
        } else if (i17 == -1004) {
            m2.j(z0Var.x(), "onInfo, special error, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
            kf.d dVar = z0Var.V;
            if (dVar != null) {
                ((g) dVar).a(i16, i17);
            }
        } else if (i16 == 3) {
            if (z0Var.I) {
                m2.j(z0Var.x(), "onMediaPlayerVideoFirstFrame", null);
            } else {
                m2.j(z0Var.x(), "onMediaPlayerVideoFirstFrame, mp released", null);
            }
        }
        m71.e eVar3 = z0Var.f365315n;
        if (eVar3 != null && eVar3.isPlaying()) {
            z16 = true;
        }
        if (z16 && z0Var.M && z0Var.N) {
            z0Var.Y = new AtomicBoolean(true);
            z0Var.z();
        }
    }
}
