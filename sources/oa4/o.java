package oa4;

import android.content.Context;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import dv0.f1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class o implements f1 {

    /* renamed from: a */
    public final /* synthetic */ Context f317574a;

    /* renamed from: b */
    public final /* synthetic */ af5.b f317575b;

    public o(Context context, af5.b bVar) {
        this.f317574a = context;
        this.f317575b = bVar;
    }

    @Override // dv0.f1
    public final void a(boolean z16) {
        if (z16) {
            return;
        }
        x xVar = x.f317587a;
        m2.j("MicroMsg.Updater.ManualUpdaterProcessor", "app is background now, i can kill quietly", null);
        ShareTinkerInternals.killAllOtherProcess(this.f317574a);
        try {
            this.f317575b.a();
        } catch (Throwable th6) {
            x xVar2 = x.f317587a;
            m2.n("MicroMsg.Updater.ManualUpdaterProcessor", th6, "Fail to call tinker.cleanPatch.", new Object[0]);
            m2.c();
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/updater/model/ManualUpdaterProcessor$patchRollBack$1", "onScreenStateChange", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/updater/model/ManualUpdaterProcessor$patchRollBack$1", "onScreenStateChange", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
