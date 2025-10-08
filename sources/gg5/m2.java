package gg5;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Process;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class m2 implements wf5.j {
    @Override // wf5.j
    public wf5.a a(Context context, Uri uri, wf5.l lVar) {
        String str;
        w3.f("ProcessUtil", "killToolsProcess, start");
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.uid == iMyUid && runningAppProcessInfo.pid != iMyPid && (str = runningAppProcessInfo.processName) != null && str.contains("com.tencent.mm") && str.contains("tools")) {
                w3.f("ProcessUtil", "killToolsProcess, processName:" + str + ", pid:" + runningAppProcessInfo.pid);
                int i16 = runningAppProcessInfo.pid;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/xweb/util/ProcessUtil", "killToolsProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/xweb/util/ProcessUtil", "killToolsProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            }
        }
        return wf5.a.b();
    }
}
