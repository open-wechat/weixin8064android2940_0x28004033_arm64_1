package rs4;

import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ UpdaterService f349381d;

    public z0(UpdaterService updaterService) {
        this.f349381d = updaterService;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        UpdaterService updaterService = this.f349381d;
        if (((HashMap) updaterService.f181851i).size() > 0) {
            Iterator it = ((HashMap) updaterService.f181851i).values().iterator();
            while (it.hasNext()) {
                if (((w) it.next()).d()) {
                    m2.j("MicroMsg.XWeb.MM.UpdaterService", "checkAndTryStopSelf2, dont stop, some download mgr still busy", null);
                    return;
                }
            }
        }
        com.tencent.mm.sandbox.monitor.j jVar = com.tencent.mm.sandbox.monitor.k.f181810a;
        m2.j("MicroMsg.ExceptionMonitor", "isCrashWorking process:" + com.tencent.mm.app.z.f51272c, null);
        if (a3.t()) {
            m2.j("MicroMsg.ExceptionMonitor", "isCrashWorking :" + com.tencent.mm.sandbox.monitor.k.f181813d, null);
            z16 = com.tencent.mm.sandbox.monitor.k.f181813d;
        } else {
            z16 = false;
        }
        if (z16) {
            m2.j("TBSDownloadMgr", "is still busy", null);
        } else {
            updaterService.stopSelf();
        }
    }
}
