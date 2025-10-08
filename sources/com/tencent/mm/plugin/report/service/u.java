package com.tencent.mm.plugin.report.service;

import android.os.Process;
import com.tencent.mars.Mars;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.k2;

/* loaded from: classes9.dex */
public class u implements Runnable {
    public u(KVCommCrossProcessReceiver kVCommCrossProcessReceiver) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (k2.d(a3.f181960a)) {
            m2.e("MicroMsg.KVCommCrossProcessReceiver", "KVCommCrossProcessReceiver shut_down_weixin need to kill process", null);
            m2.c();
            Mars.onSingalCrash(0);
            int iMyPid = Process.myPid();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMyPid));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/report/service/KVCommCrossProcessReceiver$4", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/plugin/report/service/KVCommCrossProcessReceiver$4", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        }
    }
}
