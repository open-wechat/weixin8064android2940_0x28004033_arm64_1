package d31;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import eo.g0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wk5.n0;

/* loaded from: classes6.dex */
public final class u implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final u f207735d = new u();

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Context context = a3.f181960a;
        PendingIntent activity = PendingIntent.getActivity(context, -1, context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()), g0.a(268435456));
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        kotlin.jvm.internal.o.d(alarmManager);
        long jCurrentTimeMillis = System.currentTimeMillis() + 100;
        je0.a aVar = new je0.a();
        aVar.c(activity);
        ThreadLocal threadLocal = je0.c.f279565a;
        aVar.c(Long.valueOf(jCurrentTimeMillis));
        aVar.c(1);
        ie0.a.d(alarmManager, aVar.b(), "com/tencent/mm/plugin/appbrand/game/util/WAGameSelfRestart", "prepare_restart", "()V", "android/app/AlarmManager_EXEC_", "set", "(IJLandroid/app/PendingIntent;)V");
        int iIntValue = ((Integer) aVar.a(0)).intValue();
        je0.c.f279565a.set(aVar);
        alarmManager.set(iIntValue, ((Long) aVar.a(1)).longValue(), (PendingIntent) je0.c.a().a(2));
        ie0.a.f(alarmManager, "com/tencent/mm/plugin/appbrand/game/util/WAGameSelfRestart", "prepare_restart", "()V", "android/app/AlarmManager_EXEC_", "set", "(IJLandroid/app/PendingIntent;)V");
        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        kotlin.jvm.internal.o.f(runningAppProcesses, "getRunningAppProcesses(...)");
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            String processName = runningAppProcessInfo.processName;
            kotlin.jvm.internal.o.f(processName, "processName");
            if (n0.y(processName, a3.f181961b + ':', false)) {
                int i17 = runningAppProcessInfo.pid;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i17));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/game/util/WAGameSelfRestart", "suicide", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/plugin/appbrand/game/util/WAGameSelfRestart", "suicide", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            }
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iMyPid));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/game/util/WAGameSelfRestart", "suicide", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(obj2, "com/tencent/mm/plugin/appbrand/game/util/WAGameSelfRestart", "suicide", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
