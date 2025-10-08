package hy2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Process;
import android.view.Display;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import dv0.f1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class w implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f265688a;

    public w(r rVar) {
        this.f265688a = rVar;
    }

    @Override // dv0.f1
    public void a(boolean z16) {
        boolean z17;
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 2;
        voipEvent.e();
        boolean z18 = voipEvent.f52287h.f214616b;
        boolean zH = gp.b.H();
        Context context = a3.f181960a;
        this.f265688a.getClass();
        try {
            for (Display display : ((DisplayManager) context.getApplicationContext().getSystemService("display")).getDisplays()) {
                if (display.getState() == 2) {
                    z17 = true;
                    break;
                }
            }
        } catch (Throwable th6) {
            m2.n("Tinker.HotPatchApplyService", th6, "Fail to fetch status of displays.", new Object[0]);
        }
        z17 = false;
        if (z16 || z17 || z18 || zH) {
            return;
        }
        m2.j("Tinker.HotPatchApplyService", "app is background now, i can kill quietly", null);
        ShareTinkerInternals.killAllOtherProcess(a3.f181960a);
        try {
            ((du.i0) ((eu.o0) bv4.n0.c(eu.o0.class))).getClass();
        } catch (Throwable th7) {
            m2.n("Tinker.HotPatchApplyService", th7, "Fail to call tinker.cleanPatch.", new Object[0]);
            m2.c();
        }
        if (!ky2.o.f294569a) {
            throw new RuntimeException("cleanPatch but tinker is not installed");
        }
        af5.b.c(com.tencent.mm.app.z.f51270a.getApplication()).a();
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/hp/model/HotpatchIPXXApplyService$3", "onScreenStateChange", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/hp/model/HotpatchIPXXApplyService$3", "onScreenStateChange", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
