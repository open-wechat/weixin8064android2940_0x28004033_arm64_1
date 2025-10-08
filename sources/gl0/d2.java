package gl0;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import java.util.List;

/* loaded from: classes11.dex */
public final class d2 extends j2 {
    public d2() {
        super(2);
    }

    @Override // gl0.j2
    public boolean a() throws SecurityException {
        String str;
        if (!j2.f254112b.a()) {
            return false;
        }
        String str2 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        String str3 = com.tencent.matrix.lifecycle.owners.f0.f34148q;
        String str4 = com.tencent.matrix.lifecycle.owners.f0.f34153v;
        p1 p1VarA = p1.f254161d.a();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        List<ActivityManager.RunningTaskInfo> listH = p1VarA.h(context);
        boolean z16 = false;
        for (ActivityManager.RunningTaskInfo runningTaskInfo : listH) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "LastUI: runningTask=" + runningTaskInfo.topActivity, null);
            ComponentName componentName = runningTaskInfo.topActivity;
            if (componentName != null) {
                kotlin.jvm.internal.o.d(componentName);
                if (kotlin.jvm.internal.o.b(componentName.getClassName(), "com.tencent.mm.ui.LauncherUI")) {
                    z16 = true;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "LastUI: getRecentScene=" + str3 + ", getVisibleScene=" + str4, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.Recycler", "LastUI: taskSize=" + listH.size() + ", launcherUiAtTop=" + z16, null);
        if (nl.k.j(nl.k.N, null, 1, null)) {
            t tVar = t0.f254211j;
            long j16 = t0.f254212k.f254219g;
            str = str4;
            long jMax = Math.max(3600000L, a3.f254075d.a().e() * 2 * 60000);
            if (j16 > 0 && System.currentTimeMillis() - j16 >= jMax && listH.size() <= 1) {
                return true;
            }
        } else {
            str = str4;
        }
        if ((!listH.isEmpty()) && !z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: launcherUiAtTop=false", null);
        } else {
            if (ph5.c0.i("com.tencent.mm.ui.LauncherUI#MainUI", "com.tencent.mm.ui.LauncherUI#MvvmAddressUIFragment", "com.tencent.mm.ui.LauncherUI#FindMoreFriendsUI", "com.tencent.mm.ui.LauncherUI#MoreTabUI").contains(str) || (kotlin.jvm.internal.o.b("com.tencent.mm.ui.LauncherUI", str3) && kotlin.jvm.internal.o.b("?", str))) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: recentScene=" + str3 + ", visibleScene=" + str, null);
        }
        return false;
    }

    @Override // gl0.j2
    public t2 b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingBg", null);
        if (a()) {
            return a3.b(a3.f254075d.a(), this.f254121a);
        }
        return null;
    }
}
