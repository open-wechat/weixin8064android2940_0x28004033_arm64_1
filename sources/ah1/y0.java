package ah1;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f3534d;

    public y0(boolean z16) {
        this.f3534d = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        boolean z16 = this.f3534d;
        Set taskStateChangeListeners = com.tencent.mm.plugin.backup.roambackup.q0.f87258c;
        kotlin.jvm.internal.o.f(taskStateChangeListeners, "taskStateChangeListeners");
        synchronized (taskStateChangeListeners) {
            Iterator it = taskStateChangeListeners.iterator();
            while (it.hasNext()) {
                ((t1) ((bh1.d) it.next())).b(z16, com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_COMPLETED, jh1.i0.f279969f);
            }
        }
    }
}
