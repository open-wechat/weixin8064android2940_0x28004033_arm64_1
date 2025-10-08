package bv4;

import android.os.Looper;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinWorkerThread;

/* loaded from: classes8.dex */
public class l0 extends ForkJoinWorkerThread {

    /* renamed from: d */
    public final /* synthetic */ ForkJoinPool f18392d;

    /* renamed from: e */
    public final /* synthetic */ m0 f18393e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, ForkJoinPool forkJoinPool, ForkJoinPool forkJoinPool2) {
        super(forkJoinPool);
        this.f18393e = m0Var;
        this.f18392d = forkJoinPool2;
    }

    @Override // java.util.concurrent.ForkJoinWorkerThread
    public void onStart() {
        super.onStart();
        m0 m0Var = this.f18393e;
        if (m0Var.f18396d != null) {
            Looper looperH = k0.INSTANCE.h();
            try {
                ThreadLocal threadLocal = (ThreadLocal) m0Var.f18396d.get(null);
                if (threadLocal == null) {
                    threadLocal = new ThreadLocal();
                    m0Var.f18396d.set(null, threadLocal);
                }
                threadLocal.set(looperH);
            } catch (Throwable th6) {
                m2.n("MicroMsg.ServiceManager", th6, "Fail to set Looper to init thread.", new Object[0]);
            }
        }
        m2.j("MicroMsg.ServiceManager", "[+] FJPThread, tid: %s, name: %s, java_tid: %s, priority: %s, alive_thread_count: %s", Integer.valueOf(Process.myTid()), getName(), Long.valueOf(getId()), Integer.valueOf(getPriority()), Integer.valueOf(this.f18392d.getActiveThreadCount()));
    }
}
