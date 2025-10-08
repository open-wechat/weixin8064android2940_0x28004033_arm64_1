package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.e2;
import java.util.Iterator;
import java.util.Set;
import ut.o1;

/* loaded from: classes7.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ float f279993d;

    /* renamed from: e */
    public final /* synthetic */ f0 f279994e;

    public l(float f16, f0 f0Var) {
        this.f279993d = f16;
        this.f279994e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.wechat.aff.affroam.s0 s0VarC;
        m2.j("MicroMsg.BaseRoamTask", "ProgressEvent percentage = %s", Float.valueOf(this.f279993d));
        f0 f0Var = this.f279994e;
        if (!f0Var.f279949h) {
            e2 e2Var = f0Var.f279946e;
            kotlin.jvm.internal.o.d(e2Var);
            long j16 = e2Var.c().f202586h;
            long jCurrentTimeMillis = System.currentTimeMillis();
            f0 f0Var2 = this.f279994e;
            long j17 = f0Var2.f279948g;
            if (j17 == -1 || j16 >= 10485760) {
                f0Var2.f279948g = jCurrentTimeMillis;
            } else if (jCurrentTimeMillis - j17 > 60000) {
                f0Var2.f279949h = true;
                com.tencent.mm.plugin.backup.roambackup.q0.f87256a.q(f0Var2.f279950i);
            }
        }
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        f0 task = this.f279994e;
        float f16 = this.f279993d;
        kotlin.jvm.internal.o.g(task, "task");
        Set refreshTaskUiListeners = com.tencent.mm.plugin.backup.roambackup.q0.f87257b;
        kotlin.jvm.internal.o.f(refreshTaskUiListeners, "refreshTaskUiListeners");
        synchronized (refreshTaskUiListeners) {
            Iterator it = refreshTaskUiListeners.iterator();
            while (it.hasNext()) {
                ((bh1.c) it.next()).E2(task, f16);
            }
        }
        o1 o1Var = (o1) bv4.n0.c(o1.class);
        long j18 = task.f279950i;
        e2 e2Var2 = task.f279946e;
        o1Var.fa(j18, (e2Var2 == null || (s0VarC = e2Var2.c()) == null) ? "" : yg1.s.b(s0VarC), (int) (f16 * 100));
    }
}
