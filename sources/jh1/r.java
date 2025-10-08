package jh1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f280008d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.z f280009e;

    /* renamed from: f */
    public final /* synthetic */ String f280010f;

    public r(f0 f0Var, com.tencent.wechat.aff.affroam.z zVar, String str) {
        this.f280008d = f0Var;
        this.f280009e = zVar;
        this.f280010f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0VarA;
        com.tencent.wechat.aff.affroam.q0 state;
        f0 f0Var = this.f280008d;
        Object obj = f0Var.f279951j;
        com.tencent.wechat.aff.affroam.z zVar = this.f280009e;
        String str = this.f280010f;
        synchronized (obj) {
            h0 h0Var = i0.f279968e;
            kotlin.jvm.internal.o.d(zVar);
            i0VarA = h0Var.a(zVar);
            if (i0VarA != i0.f279969f) {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                com.tencent.wechat.aff.affroam.q0 q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR;
                f0Var.g(q0Var, i0VarA);
                f0Var.r(q0Var);
            } else {
                kotlin.jvm.internal.o.d(str);
                if (wk5.n0.y(str, "stopped", false)) {
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    com.tencent.wechat.aff.affroam.q0 q0Var2 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED;
                    f0Var.g(q0Var2, i0VarA);
                    f0Var.r(q0Var2);
                } else {
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    com.tencent.wechat.aff.affroam.q0 q0Var3 = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_COMPLETED;
                    f0Var.g(q0Var3, i0VarA);
                    f0Var.r(q0Var3);
                }
            }
            f0Var.getClass();
            f0Var.f279953l = i0VarA;
            state = f0Var.f279952k;
        }
        m2.j("MicroMsg.BaseRoamTask", "TaskCompletedEvent newState=" + state + ", newError=" + i0VarA + ", error=" + this.f280009e + ", pkgId=" + this.f280008d.f279950i, null);
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var4 = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        f0 task = this.f280008d;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(state, "state");
        m2.j("MicroMsg.NewRoamBackupManager", "[notifyTaskComplete] pkgId=" + task.f279950i + ", state=" + state + ", error=" + i0VarA, null);
        q0Var4.r(task, state, i0VarA);
    }
}
