package com.tencent.mm.booter;

import android.os.Process;
import com.tencent.mars.comm.WakerLock;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class s0 implements Runnable {
    public s0(u0 u0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyReceiver", "checkKillProcess, canKillProcess :%b", Boolean.valueOf(NotifyReceiver.f60356h));
        synchronized (NotifyReceiver.f60353e) {
            WakerLock wakerLock = NotifyReceiver.f60349a;
            if (wakerLock != null) {
                wakerLock.unLock();
            }
            NotifyReceiver.f60349a = null;
        }
        if (NotifyReceiver.f60356h) {
            ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).getClass();
            com.tencent.mm.booter.notification.l0.f60595a.b(-1, null);
            com.tencent.mm.sdk.platformtools.m2.c();
            int iMyPid = Process.myPid();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMyPid));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/booter/NotifyReceiver$NotifyIOnSceneEnd$2", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/booter/NotifyReceiver$NotifyIOnSceneEnd$2", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        }
    }
}
