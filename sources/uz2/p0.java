package uz2;

import android.app.ActivityManager;
import android.content.ComponentName;
import cj2.i1;
import com.tencent.mm.autogen.events.FinderTeenModeChangeEvent;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dz0.w6;
import java.util.Iterator;
import java.util.List;
import pp2.b8;
import pp2.i5;
import to2.q2;

/* loaded from: classes2.dex */
public final class p0 extends com.tencent.mm.sdk.event.n {
    public p0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        ActivityManager activityManager;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        ComponentName componentName;
        String className;
        FinderTeenModeChangeEvent event = (FinderTeenModeChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        try {
            Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        } catch (Throwable th6) {
            m2.e("MicroMsg.FinderTeenModeEventListener", "FinderTeenModeEventListener callback: ams is dead", th6);
        }
        boolean zEquals = (activityManager == null || (runningTasks = activityManager.getRunningTasks(1)) == null || (runningTaskInfo = (ActivityManager.RunningTaskInfo) ph5.n0.X(runningTasks)) == null || (componentName = runningTaskInfo.baseActivity) == null || (className = componentName.getClassName()) == null) ? false : className.equals(kotlin.jvm.internal.i0.a(FinderHomeAffinityUI.class).d());
        m2.j("MicroMsg.FinderTeenModeEventListener", "finderTeenModeEvent: teen mode change\uff0c isFinderTaskForeground = " + zEquals, null);
        if (!zEquals) {
            bv4.m mVarC = bv4.n0.c(b8.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            b8.i8((b8) mVarC, false, 1, null);
        }
        w6 w6Var = (w6) bv4.n0.c(w6.class);
        boolean z16 = event.f51677g.f213412a == 1;
        w6Var.getClass();
        if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
            d05.u uVar = d05.u.f207372a;
            Iterator it = ((FinderStreamTabPreloadCore) uVar.e(w6.class).a(FinderStreamTabPreloadCore.class)).f115630e.iterator();
            while (it.hasNext()) {
                ((i1) it.next()).e(true, "clearAllCache");
            }
            cl2.e0.f24667a.c(true);
            cl2.k kVar = cl2.k.f24702a;
            StringBuilder sb6 = new StringBuilder("cacheItems size ");
            com.tencent.mm.sdk.platformtools.c0 c0Var = cl2.k.f24703b;
            sb6.append(c0Var.f182001e);
            m2.j("Finder.FinderCache", sb6.toString(), null);
            c0Var.a();
            cl2.k.f24704c.clear();
            ((to2.l0) uVar.e(w6.class).a(to2.l0.class)).I3();
            q2 q2Var = (q2) uVar.e(w6.class).a(q2.class);
            q2Var.f366339e.clear();
            q2Var.f366340f.clear();
            q2Var.f366341g.clear();
            if (z16) {
                w6Var.ke().J();
            }
            t1 t1Var = (t1) ((i5) bv4.n0.c(i5.class));
            t1Var.getClass();
            m2.j("Finder.ContactService", "[clearFollowStateCache]", null);
            t1Var.f118769h.clear();
        }
        return true;
    }
}
