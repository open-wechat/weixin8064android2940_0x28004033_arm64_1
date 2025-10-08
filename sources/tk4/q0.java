package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f365288d;

    public q0(z0 z0Var) {
        this.f365288d = z0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        z0 z0Var = this.f365288d;
        if (!z0Var.I) {
            m2.j(z0Var.x(), "onMediaPlayerPrepared, mp released", null);
            return;
        }
        m2.j(z0Var.x(), "onPrepared", null);
        boolean z16 = true;
        z0Var.f365323u = true;
        z0Var.s();
        b1 b1Var = z0Var.X;
        m71.e eVar = z0Var.f365315n;
        int duration = eVar != null ? eVar.getDuration() : 0;
        a1 a1Var = b1Var.f365230a;
        if (a1Var.f365217e <= 0) {
            boolean z17 = x8.f182599a;
            a1Var.f365217e = System.currentTimeMillis();
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(1379L, 21L, 1L, false);
            long j16 = a1Var.f365217e - a1Var.f365216d;
            a1Var.f365218f = j16;
            g0Var.idkeyStat(1379L, 22L, j16, false);
            m2.j("MicroMsg.WebViewVideoProfileReport", "onMediaPlayerVideoPrepareEnd, prepareTime:%s", Long.valueOf(j16));
        }
        if (a1Var.f365215c <= 0 && duration > 0) {
            long j17 = (long) ((duration * 1.0d) / 1000);
            a1Var.f365215c = j17;
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var2.idkeyStat(1379L, 26L, 1L, false);
            g0Var2.idkeyStat(1379L, 24L, j17, false);
            m2.j("MicroMsg.WebViewVideoProfileReport", "onMediaPlayerVideoPrepareEnd, duration:%s", Long.valueOf(j17));
        }
        if (z0Var.J()) {
            q qVar = z0Var.U;
            if (qVar != null) {
                m71.e eVar2 = z0Var.f365315n;
                int videoWidth = eVar2 != null ? eVar2.getVideoWidth() : 0;
                m71.e eVar3 = z0Var.f365315n;
                int videoHeight = eVar3 != null ? eVar3.getVideoHeight() : 0;
                m71.e eVar4 = z0Var.f365315n;
                int duration2 = eVar4 != null ? eVar4.getDuration() : 0;
                String str = qVar.f365272a;
                m2.j(str, "onVideoLoadedMetaData width=" + videoWidth + ", height=" + videoHeight + ", duration=" + duration2, null);
                try {
                    JSONObject jSONObjectC = qVar.c();
                    jSONObjectC.put("width", videoWidth);
                    jSONObjectC.put("height", videoHeight);
                    double d16 = (duration2 * 1.0d) / 1000;
                    qVar.f365275d = d16;
                    jSONObjectC.put("duration", d16);
                    qVar.a("onVideoLoadedMetaData", jSONObjectC);
                } catch (JSONException e16) {
                    m2.e(str, "onVideoLoadedMetaData fail", e16);
                }
            }
            q qVar2 = z0Var.U;
            if (qVar2 != null) {
                String str2 = qVar2.f365272a;
                m2.j(str2, "onWaitingMoovReport", null);
                try {
                    qVar2.d("WaitingMoov", null);
                } catch (JSONException e17) {
                    m2.e(str2, "onWaitingMoovReport fail", e17);
                }
            }
            q qVar3 = z0Var.U;
            if (qVar3 != null) {
                String str3 = qVar3.f365272a;
                m2.j(str3, "onWaitingPreDataReport", null);
                try {
                    qVar3.d("WaitingPreData", null);
                } catch (JSONException e18) {
                    m2.e(str3, "onWaitingPreDataReport fail", e18);
                }
            }
            q qVar4 = z0Var.U;
            if (qVar4 != null) {
                String str4 = qVar4.f365272a;
                m2.j(str4, "onWaitingReadyReport", null);
                try {
                    JSONObject jSONObjectC2 = qVar4.c();
                    jSONObjectC2.put("state", 5);
                    jSONObjectC2.put("extInfo", qVar4.b());
                    qVar4.d("WaitingReady", jSONObjectC2);
                } catch (JSONException e19) {
                    m2.e(str4, "onWaitingReadyReport fail", e19);
                }
            }
            q qVar5 = z0Var.U;
            if (qVar5 != null) {
                String str5 = qVar5.f365272a;
                m2.j(str5, "onWaitingPlayReport", null);
                try {
                    z0 z0Var2 = qVar5.f365274c;
                    if (kotlin.jvm.internal.o.b(z0Var2 != null ? z0Var2.D : null, null)) {
                        qVar5.f365278g++;
                    } else {
                        qVar5.f365278g = 0;
                    }
                    qVar5.d("WaitingPlay", null);
                } catch (JSONException e26) {
                    m2.e(str5, "onWaitingPlayReport fail", e26);
                }
            }
        }
        long j18 = z0Var.f365321s;
        if (j18 > 0) {
            z0Var.H(j18);
            z0Var.f365321s = 0L;
        }
        z0Var.x();
        if (z0Var.M) {
            m2.j(z0Var.x(), "onPrepared, stop video auto play when webview in background", null);
            if (!z0Var.f365322t && !z0Var.f365324v) {
                z16 = false;
            }
            z0Var.Y = new AtomicBoolean(z16);
            return;
        }
        if (!z0Var.f365322t && !z0Var.f365324v) {
            m2.j(z0Var.x(), "onPrepared, not set start play when prepared", null);
        } else {
            m2.j(z0Var.x(), "onPrepared, start play when prepared, mStartWhenPrepared:%s, mControlStartWhenPrepared:%s", Boolean.valueOf(z0Var.f365322t), Boolean.valueOf(z0Var.f365324v));
            z0Var.A(z0Var.f365322t, true);
        }
    }
}
