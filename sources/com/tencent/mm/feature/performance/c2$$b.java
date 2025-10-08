package com.tencent.mm.feature.performance;

import android.os.Process;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import com.tencent.matrix.hook.junwind.JUnwindJni;
import com.tencent.matrix.hook.junwind.ThreadKillerJni;
import com.tencent.matrix.lifecycle.owners.ForegroundServiceLifecycleOwner;
import com.tencent.matrix.lifecycle.owners.OverlayWindowLifecycleOwner;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final /* synthetic */ class c2$$b implements nh.l0 {
    @Override // nh.l0
    public final void a(yg.y2 y2Var) {
        int iB = nh.d.b() + 1;
        String strValueOf = String.valueOf(DateFormat.format("yyyyMMdd", System.currentTimeMillis()));
        if (!TextUtils.isEmpty(strValueOf)) {
            com.tencent.mm.sdk.platformtools.r4.G().putInt("battery_tkill_count_".concat(strValueOf), iB);
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
        boolean z16 = false;
        for (JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesEntry threadJiffiesEntry : y2Var.f436550a) {
            if (threadJiffiesEntry.f33981e.toUpperCase().contains("R")) {
                final String str = threadJiffiesEntry.f33979c;
                final int i16 = threadJiffiesEntry.f33978b;
                if (wg.t.k().c().a() >= 1200000 && !TextUtils.isEmpty(str)) {
                    boolean zHasOverlayWindow = OverlayWindowLifecycleOwner.INSTANCE.hasOverlayWindow();
                    boolean zHasForegroundService = ForegroundServiceLifecycleOwner.INSTANCE.hasForegroundService();
                    com.tencent.mm.sdk.platformtools.m2.j("Matrix.battery.BatteryCanaryConfigs", "floatView = " + zHasOverlayWindow + ", fgSrv = " + zHasForegroundService, null);
                    if (!zHasOverlayWindow && !zHasForegroundService) {
                        String[] strArrSplit = String.valueOf(qy1.d.g().j("clicfg_battery_thread_cooling_list", (nl.l.b() || nl.l.c()) ? ".raster;Loader:Extract;readercontainer;readercachepars;main.thread;video_jitter" : "raster", false, true)).split(";");
                        int length = strArrSplit.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length) {
                                break;
                            }
                            if (str.contains(strArrSplit[i17])) {
                                com.tencent.mm.sdk.platformtools.m2.s("Matrix.battery.BatteryCanaryConfigs", "cooling down thread: " + str + ", tid = " + i16, null);
                                StringBuilder sb6 = new StringBuilder("tid-");
                                sb6.append(i16);
                                zn.a.a(1, "coolingDown", null, null, str, sb6.toString());
                                ((rd5.t0) rd5.t0.f344539d).j(new Runnable() { // from class: nh.d$$b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String str2 = str;
                                        int i18 = i16;
                                        boolean z17 = JUnwindJni.f34058a;
                                        if (JUnwindJni.f34058a) {
                                            m2.s("Matrix.battery.BatteryCanaryConfigs", "tkill thread: " + str2 + ", tid = " + i18, null);
                                            int iMyPid = Process.myPid();
                                            if (!JUnwindJni.f34058a) {
                                                throw new RuntimeException("Check #isSupported() before calling!");
                                            }
                                            m2.s("Matrix.battery.BatteryCanaryConfigs", "ret=" + ThreadKillerJni.f34068a.nativeTgkill(true, iMyPid, i18, 6), null);
                                        }
                                    }
                                }, 60000L);
                                break;
                            }
                            i17++;
                        }
                    }
                }
            }
            if (nl.l.c() && !z16 && (threadJiffiesEntry.f33979c.contains("video_jitter_bu") || threadJiffiesEntry.f33979c.contains("JSBizRenderJsEn") || threadJiffiesEntry.f33979c.contains("readercachepars") || threadJiffiesEntry.f33979c.contains("readercontainer") || threadJiffiesEntry.f33979c.contains("main.thread"))) {
                z16 = true;
            }
        }
        if (z16) {
            final com.tencent.mm.plugin.performance.watchdogs.j jVar = com.tencent.mm.plugin.performance.watchdogs.j.f144258p;
            jVar.getClass();
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.performance.watchdogs.j$$a
                @Override // java.lang.Runnable
                public final void run() {
                    j jVar2 = jVar;
                    jVar2.getClass();
                    try {
                        m2.e("MicroMsg.FDWatchDog", ">>>>>>>>>>>> FD DUMP: total count = %d", Integer.valueOf(jVar2.a()));
                        jVar2.f();
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.FDWatchDog", th6, "dump fd err", new Object[0]);
                    }
                }
            });
        }
        ke3.a aVar = ke3.a.INSTANCE;
        if (((ne3.b) aVar.a(ne3.b.class)).f310805g.e()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PluginPerformance", "Dump pthread report", null);
            ((ne3.b) aVar.a(ne3.b.class)).s(false);
        }
    }
}
