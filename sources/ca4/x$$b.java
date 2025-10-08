package ca4;

import android.os.Process;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final /* synthetic */ class x$$b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            m2.e("MatrixTrafficCollector", "Kill self, because current process cost too much mobile traffic at background.", null);
            int iMyPid = Process.myPid();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iMyPid));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/trafficmonitor/MatrixTrafficCollector", "lambda$safeCheck$2", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/plugin/trafficmonitor/MatrixTrafficCollector", "lambda$safeCheck$2", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        }
    }
}
