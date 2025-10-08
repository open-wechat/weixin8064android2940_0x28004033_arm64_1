package com.tencent.mm.plugin.taskbar.ui;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class a0 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f162653e;

    public a0(z zVar) {
        this.f162653e = zVar;
    }

    @Override // de5.g
    public String getKey() {
        return "MicroMsg.TaskBarAnimController#startMonitorRunnable";
    }

    @Override // java.lang.Runnable
    public void run() {
        b44.d dVar = b44.d.INSTANCE;
        if (dVar.f11951h) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "doStart performanceMonitor", null);
        if (!dVar.f11951h) {
            dVar.f11951h = true;
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Metronome", "[start] stack:%s", new c4());
            dVar.h().postFrameCallback(dVar);
        }
        b44.f fVar = b44.f.INSTANCE;
        synchronized (fVar.f11959g) {
            if (fVar.f11957e) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PerformanceMonitor", "already running and ignore this requestStartMonitor. If you want run a new one, stop first.", null);
            } else {
                de5.c cVar = fVar.f11958f;
                if (cVar != null) {
                    cVar.cancel(false);
                }
                System.gc();
                fVar.f11956d.clear();
                fVar.f11956d.put(1, new b44.a());
                fVar.f11958f = ((rd5.t0) rd5.t0.f344539d).d(new b44.e(fVar), 0L, 5L);
                fVar.f11957e = true;
            }
        }
        z zVar = this.f162653e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "delayStopMonitor hasStartMonitor: %b, hasDelayStopMonitor: %b, delay: %d", Boolean.valueOf(zVar.D), Boolean.valueOf(zVar.E), 10000L);
        if (!zVar.D || zVar.E) {
            return;
        }
        de5.b bVar = zVar.C;
        if (bVar != null) {
            bVar.b();
        }
        zVar.C = new c0(zVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskBarAnimController", "execute stopMonitorRunnable", null);
        zVar.E = true;
        ((rd5.t0) rd5.t0.f344539d).k(zVar.C, 10000L, "AppBrandDesktopPerformanceMonitor");
    }
}
