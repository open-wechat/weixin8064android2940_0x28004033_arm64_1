package rq4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.util.SparseIntArray;
import com.tencent.mm.sdk.platformtools.b8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;

/* loaded from: classes8.dex */
public abstract class b {
    public static int a(Context context, String str) {
        if (context != null && str != null && str.length() != 0) {
            try {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                    if (str.equals(runningAppProcessInfo.processName)) {
                        return runningAppProcessInfo.pid;
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.ProcessOperator", e16, "", new Object[0]);
            }
        }
        return 0;
    }

    public static b8 b(Context context) {
        b8 b8Var = new b8();
        if (context != null) {
            try {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses()) {
                    b8Var.a(runningAppProcessInfo.processName, runningAppProcessInfo.pid);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.ProcessOperator", e16, "", new Object[0]);
            }
        }
        return b8Var;
    }

    public static void c(Context context) {
        int i16;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        int iMyPid = Process.myPid();
        int iMyUid = Process.myUid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.uid == iMyUid && (i16 = runningAppProcessInfo.pid) != iMyPid) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/process/ProcessOperator", "killAllProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/process/ProcessOperator", "killAllProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(Integer.valueOf(iMyPid));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/process/ProcessOperator", "killAllProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/process/ProcessOperator", "killAllProcess", "(Landroid/content/Context;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    public static boolean d(Context context, String... strArr) {
        if (context == null || strArr == null || strArr.length == 0) {
            return false;
        }
        b8 b8VarB = b(context);
        int length = strArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            String str = strArr[i16];
            SparseIntArray sparseIntArray = b8VarB.f181996a;
            int iIndexOfKey = str == null ? -1 : sparseIntArray.indexOfKey(str.hashCode());
            if (iIndexOfKey >= 0) {
                int iValueAt = sparseIntArray.valueAt(iIndexOfKey);
                m2.j("MicroMsg.ProcessOperator", "killProcess(pid : %s, process : %s)", Integer.valueOf(iValueAt), str);
                try {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(Integer.valueOf(iValueAt));
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/process/ProcessOperator", "killProcess", "(Landroid/content/Context;[Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                    Process.killProcess(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(obj, "com/tencent/mm/process/ProcessOperator", "killProcess", "(Landroid/content/Context;[Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                } catch (Throwable th6) {
                    m2.e("MicroMsg.ProcessOperator", "killProcess, process[%s] pid[%d], e=%s", str, Integer.valueOf(iValueAt), th6);
                }
            }
        }
        return true;
    }
}
