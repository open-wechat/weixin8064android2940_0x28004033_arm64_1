package lo4;

import android.os.Process;
import c70.r3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.service.CommonProcessService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f298931d;

    public i(j jVar) {
        this.f298931d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        CommonProcessService commonProcessService;
        if (r3.b()) {
            return;
        }
        j jVar = this.f298931d;
        jVar.getClass();
        if (kv1.c.f294234a) {
            z16 = false;
        } else {
            m2.j("MicroMsg.PluginExDeviceProcess", "ExDeviceProcessBusyMonitor.isBusy(): false", null);
            z16 = true;
        }
        m2.j("MicroMsg.PluginExDeviceProcess", "needKill: %s, workingFlag: %s", Boolean.valueOf(z16), Integer.valueOf(kv1.c.f294235b));
        if (!z16) {
            jVar.f298932d.postDelayed(jVar.f298933e, 20000L);
            return;
        }
        jVar.getClass();
        WeakReference weakReference = CommonProcessService.f182715h;
        if (weakReference != null && (commonProcessService = (CommonProcessService) weakReference.get()) != null) {
            commonProcessService.stopSelf();
            m2.j("MicroMsg.PluginExDeviceProcess", "Stop service %s", commonProcessService);
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin_support/PluginExDeviceProcess", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin_support/PluginExDeviceProcess", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
