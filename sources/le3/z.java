package le3;

import android.app.ActivityManager;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public class z implements Runnable {
    public z(d0 d0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = d0.f297984d;
        try {
            r6 r6Var = new r6(a3.f181960a.getExternalCacheDir(), ke3.b.a("\u00a2\u00b4\u00bd\u00be\u0098\u00a4\u00a8\u00a3\u00a4"));
            if (r6Var.m()) {
                HashSet hashSet = new HashSet(16);
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
                int iMyUid = Process.myUid();
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.uid == iMyUid) {
                        hashSet.add(Integer.valueOf(runningAppProcessInfo.pid));
                    }
                }
                r6[] r6VarArrF = r6Var.F(new y());
                if (r6VarArrF == null) {
                    return;
                }
                for (r6 r6Var2 : r6VarArrF) {
                    try {
                        int iD1 = x8.D1(r6Var2.getName().split("\\.")[1], 0);
                        if (iD1 != 0 && !hashSet.contains(Integer.valueOf(iD1))) {
                            r6Var2.l();
                        }
                    } catch (Throwable th6) {
                        m2.n(str, th6, "Explained by code.", new Object[0]);
                    }
                }
            }
        } catch (Throwable th7) {
            m2.n(str, th7, "Explained by code.", new Object[0]);
        }
    }
}
