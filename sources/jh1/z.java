package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.e2;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f280032d;

    public z(f0 f0Var) {
        this.f280032d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.wechat.aff.affroam.q0 q0Var;
        i0 i0Var;
        com.tencent.wechat.aff.affroam.p0 p0VarA;
        com.tencent.wechat.aff.affroam.q0 q0Var2;
        if (this.f280032d.b()) {
            m2.e("MicroMsg.BaseRoamTask", "State error. Try start a task at " + this.f280032d.f279952k, null);
            return;
        }
        e2 e2Var = this.f280032d.f279946e;
        if (e2Var != null && (p0VarA = e2Var.a()) != null && (q0Var2 = p0VarA.f202537g) != null && (q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING || q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_RUNNING || q0Var2 == com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_IMPORTING)) {
            m2.e("MicroMsg.BaseRoamTask", "State error. State of inner task is " + q0Var2, null);
            return;
        }
        m2.j("MicroMsg.BaseRoamTask", "There is no running task for pkgId=" + this.f280032d.f279950i + ". Now, we can start a new task or resume the exist task.", null);
        f0 f0Var = this.f280032d;
        ((rd5.t0) rd5.t0.f344539d).A(f0Var.n());
        f0Var.f279960s = true;
        f0Var.f279945d = System.currentTimeMillis();
        f0Var.f279954m = 1;
        synchronized (f0Var.f279951j) {
            q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING;
            i0Var = i0.f279969f;
            f0Var.g(q0Var, i0Var);
            f0Var.r(q0Var);
            f0Var.f279953l = i0Var;
        }
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(f0Var, q0Var, i0Var);
        f0Var.j();
    }
}
