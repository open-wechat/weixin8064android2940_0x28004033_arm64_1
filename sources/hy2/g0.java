package hy2;

import android.content.Context;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import dv0.f1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class g0 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f265644a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ af5.b f265645b;

    public g0(d0 d0Var, Context context, af5.b bVar) {
        this.f265644a = context;
        this.f265645b = bVar;
    }

    @Override // dv0.f1
    public void a(boolean z16) {
        if (z16) {
            return;
        }
        m2.j("Tinker.SyncResponseProcessor", "app is background now, i can kill quietly", null);
        ShareTinkerInternals.killAllOtherProcess(this.f265644a);
        try {
            this.f265645b.a();
        } catch (Throwable th6) {
            m2.n("Tinker.SyncResponseProcessor", th6, "Fail to call tinker.cleanPatch.", new Object[0]);
            m2.c();
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/hp/model/SyncResponseProcessor$3", "onScreenStateChange", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/plugin/hp/model/SyncResponseProcessor$3", "onScreenStateChange", "(Z)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
