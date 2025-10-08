package m44;

import android.app.ActivityManager;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class z1 implements Runnable {
    public z1(t1 t1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.equals(z9.f182650b)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProcessOperator", "killAllProcessWithoutPush: skip:" + runningAppProcessInfo.processName, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProcessOperator", "killAllProcessWithoutPush: kill other:" + runningAppProcessInfo.processName, null);
                if (runningAppProcessInfo.uid == iMyUid && (i16 = runningAppProcessInfo.pid) != iMyPid) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/process/ProcessOperator", "killAllProcessWithoutPush", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/process/ProcessOperator", "killAllProcessWithoutPush", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProcessOperator", "killAllProcessWithoutPush: kill this", null);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iMyPid));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/process/ProcessOperator", "killAllProcessWithoutPush", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/process/ProcessOperator", "killAllProcessWithoutPush", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
