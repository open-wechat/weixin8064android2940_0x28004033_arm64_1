package xu4;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f427822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f427823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f427824f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f427825g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f427826h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f427827i;

    public j(k kVar, long j16, long j17, long j18, long j19, long j26) {
        this.f427827i = kVar;
        this.f427822d = j16;
        this.f427823e = j17;
        this.f427824f = j18;
        this.f427825g = j19;
        this.f427826h = j26;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        if (com.tencent.mm.app.x.INSTANCE.f51246n) {
            return;
        }
        m2.e("MicroMsg.MMDataBase", "vacuum too slow, kill self", null);
        this.f427827i.f427829e.f427830d.b();
        ql3.f fVar = ql3.f.INSTANCE;
        k kVar = this.f427827i;
        fVar.c(25824, kVar.f427828d, kVar.f427829e.f427830d.j(), Long.valueOf(this.f427822d), Long.valueOf(Math.min(this.f427823e, this.f427824f)), Long.valueOf(this.f427825g), "slow-kill", 0, Long.valueOf(this.f427826h), 0, 0, 0, 0, 0);
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException unused) {
        }
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/storagebase/MMDataBase$4$1$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/storagebase/MMDataBase$4$1$1", "run", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }
}
