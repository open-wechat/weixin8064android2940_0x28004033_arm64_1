package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Process;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class p6 implements Runnable {
    public p6(q6 q6Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$2$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/setting/ui/setting/SettingsAboutSystemUI$2$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
