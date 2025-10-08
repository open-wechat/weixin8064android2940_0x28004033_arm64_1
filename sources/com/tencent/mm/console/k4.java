package com.tencent.mm.console;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class k4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        int intExtra = intent.getIntExtra("pid", 0);
        if (intExtra == 0) {
            return;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = ((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses().iterator();
        while (it.hasNext()) {
            if (it.next().pid == intExtra) {
                co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "\u8fdb\u7a0b\u91cd\u542f: " + intExtra, 1).show();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(intExtra));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/console/Shell$86", "exec", "(Landroid/content/Intent;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/console/Shell$86", "exec", "(Landroid/content/Intent;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                return;
            }
        }
    }
}
