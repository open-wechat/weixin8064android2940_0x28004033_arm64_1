package gg5;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class i2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String str;
        w3.f("ProcessUtil", "killGpuProcess, start");
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        boolean z16 = false;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.uid == iMyUid && runningAppProcessInfo.pid != iMyPid && (str = runningAppProcessInfo.processName) != null && str.contains("xweb_privileged_process")) {
                w3.f("ProcessUtil", "killGpuProcess, processName:" + str + ", pid:" + runningAppProcessInfo.pid);
                int i16 = runningAppProcessInfo.pid;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/xweb/util/ProcessUtil", "killGpuProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/xweb/util/ProcessUtil", "killGpuProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                z16 = true;
            }
        }
        if (!z16) {
            w3.f("ProcessUtil", "killGpuProcess, try force kill gpu process");
            zf5.j.d(80025, null);
        }
        return wf5.a.b();
    }
}
