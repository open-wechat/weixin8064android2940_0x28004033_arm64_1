package gl0;

import android.os.Process;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.autogen.events.BackupCoreResetEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.sdk.platformtools.MMNativeJpeg;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.nb;
import dl.ij;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import nt0.n8;

/* loaded from: classes9.dex */
public final class n1 implements Runnable {

    /* renamed from: d */
    public static final n1 f254146d = new n1();

    @Override // java.lang.Runnable
    public final void run() {
        if (AppUIForegroundOwner.INSTANCE.isForeground()) {
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Manager", "skip suicide: we're on foreground when suicide message was handled.", null);
                p1.f254161d.a().k(false);
                return;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.proc.Manager", th6, "exception occurred.", new Object[0]);
                return;
            }
        }
        ((ur.b1) qp4.p.f338844a).getClass();
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMAppMgr", "on kill proc: exitApplicationDirectly, pid=" + Process.myPid(), null);
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MMAppMgr", "exitApplicationDirectly", new Object[0]);
        nl.g0.f312543a.d(ph5.b0.c(Integer.valueOf(Process.myPid())));
        rg0.j1.i().f345513a.f345606g.g(false);
        MMNativeJpeg.Destroy();
        if (n8.e() != null && n8.e().f66669d != null) {
            n8.e().f66669d.i1(false);
        }
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI != null) {
            launcherUI.finish();
        }
        com.tencent.mm.plugin.report.service.f0.e(8);
        new BackupCoreResetEvent().e();
        LogoutEvent logoutEvent = new LogoutEvent();
        ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = 2;
        logoutEvent.e();
        nb.k();
        com.tencent.mm.sdk.platformtools.m2.a();
        nl.k kVar = nl.k.N;
        if (kVar.h()) {
            if (kVar.h()) {
                Iterator it = ((ArrayList) zg.c.n(com.tencent.mm.sdk.platformtools.a3.f181960a)).iterator();
                while (it.hasNext()) {
                    f4.d dVar = (f4.d) it.next();
                    if (((String) dVar.f225779b).contains(":")) {
                        String str = (String) dVar.f225779b;
                        if (!str.equals(z9.f182650b) && !str.equals(z9.f182652d)) {
                            int iIntValue = ((Integer) dVar.f225778a).intValue();
                            ArrayList arrayList = new ArrayList();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            arrayList.add(Integer.valueOf(iIntValue));
                            Object obj = new Object();
                            Collections.reverse(arrayList);
                            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/MMAppMgr", "exitApplicationDirectly", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                            Process.killProcess(((Integer) arrayList.get(0)).intValue());
                            ie0.a.f(obj, "com/tencent/mm/ui/MMAppMgr", "exitApplicationDirectly", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                        }
                    }
                }
            } else {
                rq4.b.d(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.f181961b + ":recovery", com.tencent.mm.sdk.platformtools.a3.f181961b + ":support", com.tencent.mm.sdk.platformtools.a3.f181961b + ":tools", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand0", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand1", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand2", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand3", com.tencent.mm.sdk.platformtools.a3.f181961b + ":appbrand4");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/ui/MMAppMgr", "exitApplicationDirectly", "(Z)V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/ui/MMAppMgr", "exitApplicationDirectly", "(Z)V", "java/lang/System_EXEC_", "exit", "(I)V");
    }
}
