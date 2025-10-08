package os4;

import android.app.ActivityManager;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m implements js4.g {
    public m(o oVar) {
    }

    public void a() {
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null) {
            m2.e("MicroMsg.ProcessOperator", "Fail to get ActivityManager.", null);
        } else {
            int iMyPid = Process.myPid();
            int iMyUid = Process.myUid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                if (runningAppProcessInfo.uid == iMyUid && runningAppProcessInfo.pid != iMyPid && !runningAppProcessInfo.processName.endsWith(":push")) {
                    m2.s("MicroMsg.ProcessOperator", "Kill process: %s(%s) by killAllProcessExceptPushAndSelf()", runningAppProcessInfo.processName, Integer.valueOf(runningAppProcessInfo.pid));
                    int i16 = runningAppProcessInfo.pid;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/process/ProcessOperator", "killAllProcessExceptPushAndSelf", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/process/ProcessOperator", "killAllProcessExceptPushAndSelf", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                }
            }
            m2.b();
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/routine/DefaultStartupRoutine$2", "onDensityChange", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
        System.exit(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/routine/DefaultStartupRoutine$2", "onDensityChange", "()V", "java/lang/System_EXEC_", "exit", "(I)V");
    }
}
