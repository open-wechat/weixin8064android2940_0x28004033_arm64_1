package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.feature.performance.adpf.IAdpfState;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f63516d;

    public p(s sVar) {
        this.f63516d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        wg.u uVarE;
        com.tencent.matrix.batterycanary.monitor.feature.c cVar;
        Handler handler;
        ProcessUIStartedStateOwner processUIStartedStateOwner = ProcessUIStartedStateOwner.INSTANCE;
        if (!processUIStartedStateOwner.isForeground() || (uVarE = nh.d.e()) == null || (cVar = (com.tencent.matrix.batterycanary.monitor.feature.c) uVarE.f391888h.i(com.tencent.matrix.batterycanary.monitor.feature.c.class)) == null) {
            return;
        }
        s sVar = this.f63516d;
        boolean z16 = true;
        boolean z17 = !uVarE.f391888h.f423264d.f423226p;
        long jCurrentTimeMillis = System.currentTimeMillis();
        JiffiesMonitorFeature$JiffiesSnapshot jiffiesMonitorFeature$JiffiesSnapshotK = cVar.k(z17);
        synchronized (sVar.f63532d) {
            oh5.l lVar = sVar.f63533e;
            if (lVar != null) {
                long jLongValue = jCurrentTimeMillis - ((Number) lVar.f319907d).longValue();
                oh5.l lVar2 = sVar.f63533e;
                kotlin.jvm.internal.o.d(lVar2);
                if (!((JiffiesMonitorFeature$JiffiesSnapshot) jiffiesMonitorFeature$JiffiesSnapshotK.c((JiffiesMonitorFeature$JiffiesSnapshot) lVar2.f319908e).f436476c).f436354b) {
                    throw new IllegalStateException("figureCpuLoad must be called on delta snapshot");
                }
                Integer num = dh.m.f211403a;
                int iB = fi5.d.b(new BigDecimal(String.valueOf(((((Long) r10.f33974g.f436542a).longValue() * 10) * 100.0f) / jLongValue)).setScale(2, RoundingMode.HALF_EVEN).floatValue());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", "on collect fg cpuLoad: " + iB + "%, durationMs=" + jLongValue + "ms", null);
                if (iB >= 0 && iB < 10001) {
                    IAdpfState.IMutableAdpfState iMutableAdpfState = (IAdpfState.IMutableAdpfState) ((oh5.n) sVar.f63530b).getValue();
                    iMutableAdpfState.toggle(iB > 150, new n(iB));
                    if (iMutableAdpfState.active()) {
                        ((b2) ((oh5.n) s0.f63538e).getValue()).a(120000L, 1800000L);
                    }
                    IAdpfState.IMutableAdpfState iMutableAdpfState2 = (IAdpfState.IMutableAdpfState) ((oh5.n) sVar.f63531c).getValue();
                    if (iB <= 200) {
                        z16 = false;
                    }
                    iMutableAdpfState2.toggle(z16, new o(iB));
                    if (iMutableAdpfState2.active()) {
                        ((b2) ((oh5.n) s0.f63539f).getValue()).a(120000L, 1800000L);
                    }
                }
            }
            sVar.f63533e = new oh5.l(Long.valueOf(jCurrentTimeMillis), jiffiesMonitorFeature$JiffiesSnapshotK);
        }
        if (!processUIStartedStateOwner.isForeground() || (handler = sVar.f63534f) == null) {
            return;
        }
        handler.postDelayed(this, 60000L);
    }
}
