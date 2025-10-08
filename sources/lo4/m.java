package lo4;

import android.os.Process;
import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.service.CommonProcessService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f298938d;

    public m(n nVar) {
        this.f298938d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        CommonProcessService commonProcessService;
        boolean z16 = true;
        int i16 = qy1.d.g().i("clicfg_support_auto_release", 1, true, true);
        m2.j("MicroMsg.ProcessReclaimSwitch", "isSupportProcessReclaimDisabled:" + i16, null);
        String str = z.f182616a;
        if (i16 == 0) {
            m2.j("PluginSupportProcess", "Support process reclaim disabled", null);
            return;
        }
        n nVar = this.f298938d;
        List list = nVar.f298940e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                mo4.a aVar = (mo4.a) it.next();
                if (aVar != null && aVar.d()) {
                    z16 = false;
                    break;
                }
            }
        }
        m2.j("PluginSupportProcess", "needKill:" + z16, null);
        if (z16) {
            boolean zIsBackground = ProcessDeepBackgroundOwner.INSTANCE.isBackground();
            m2.j("PluginSupportProcess", "isProcessBackground:" + zIsBackground, null);
            if (zIsBackground) {
                nVar.getClass();
                WeakReference weakReference = CommonProcessService.f182715h;
                if (weakReference != null && (commonProcessService = (CommonProcessService) weakReference.get()) != null) {
                    commonProcessService.stopSelf();
                    m2.j("PluginSupportProcess", "Stop service %s", commonProcessService);
                }
                int iMyPid = Process.myPid();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iMyPid));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin_support/PluginSupportProcess", "killSupport", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj, "com/tencent/mm/plugin_support/PluginSupportProcess", "killSupport", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                return;
            }
        }
        nVar.f298939d.postDelayed(nVar.f298941f, 15000L);
    }
}
