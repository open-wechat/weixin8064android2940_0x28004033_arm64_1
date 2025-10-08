package hc1;

import android.os.Process;
import com.tencent.mm.plugin.appbrand.app.l0;
import com.tencent.mm.plugin.appbrand.report.g0;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f260509d = new g();

    @Override // java.lang.Runnable
    public final void run() {
        ql3.f.INSTANCE.idkeyStat(365L, 5L, 1L, false);
        AtomicBoolean atomicBoolean = l0.f70817h;
        try {
            KVCommCrossProcessReceiver.d();
            com.tencent.mm.plugin.appbrand.report.d.f(true);
            g0.f82772a.c("cleanupAndSuicideInWorker", false);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandProcessSuicideLogic", e16, "sendKV", new Object[0]);
        }
        m2.c();
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/task/ipc/AppBrandKillByClientMessage$silentKill$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/task/ipc/AppBrandKillByClientMessage$silentKill$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/task/ipc/AppBrandKillByClientMessage$silentKill$1", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/plugin/appbrand/task/ipc/AppBrandKillByClientMessage$silentKill$1", "run", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
