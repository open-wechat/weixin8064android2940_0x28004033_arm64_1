package kw1;

import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ww1.b f294341d;

    /* renamed from: e */
    public final /* synthetic */ vw1.a f294342e;

    /* renamed from: f */
    public final /* synthetic */ f f294343f;

    public c(f fVar, ww1.b bVar, vw1.a aVar) {
        this.f294343f = fVar;
        this.f294341d = bVar;
        this.f294342e = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        ww1.b bVar = this.f294341d;
        int i16 = bVar.f417765f;
        vw1.a aVar = this.f294342e;
        f fVar = this.f294343f;
        if (i16 == 1) {
            lw1.a aVar2 = (lw1.a) fVar.f294350f;
            if (aVar != null) {
                nw1.f fVar2 = aVar2.f301170a;
                if (fVar2 != null) {
                    fVar2.a(aVar);
                }
            } else {
                aVar2.getClass();
            }
            q3 q3Var = fVar.f294356o;
            q3Var.removeMessages(1003);
            fVar.f294355n.getClass();
            q3Var.sendEmptyMessageDelayed(1003, sw1.b.f359417f);
        } else {
            lw1.a aVar3 = (lw1.a) fVar.f294349e;
            if (aVar != null) {
                nw1.f fVar3 = aVar3.f301170a;
                if (fVar3 != null) {
                    fVar3.a(aVar);
                }
            } else {
                aVar3.getClass();
            }
        }
        String str = bVar.f417760a;
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (jUptimeMillis2 <= 10) {
            g0.INSTANCE.idkeyStat(1409L, 4L, 1L, false);
        } else if (jUptimeMillis2 <= 100) {
            g0.INSTANCE.idkeyStat(1409L, 5L, 1L, false);
        } else if (jUptimeMillis2 <= 1000) {
            g0.INSTANCE.idkeyStat(1409L, 6L, 1L, false);
        } else {
            g0.INSTANCE.idkeyStat(1409L, 7L, 1L, false);
        }
        if (jUptimeMillis2 <= 1000) {
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(1409L, 43L, jUptimeMillis2, false);
            g0Var.idkeyStat(1409L, 44L, 1L, false);
        }
        g0 g0Var2 = g0.INSTANCE;
        g0Var2.idkeyStat(1409L, 90L, 1L, false);
        if (xw1.a.a()) {
            g0Var2.c(20176, str, 1, Long.valueOf(jUptimeMillis2), 1, "");
        }
        i.b("EdgeComputingMonitor", "[EdgeComputingMonitor] statCacheCostTime configID : %s, costTime : %d, dataSzie : %d", str, Long.valueOf(jUptimeMillis2), 1);
        xw1.a.b(bVar.f417760a, 5, aVar.f387020s);
    }
}
