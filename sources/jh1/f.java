package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f279939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f279940e;

    public f(boolean z16, f0 f0Var) {
        this.f279939d = z16;
        this.f279940e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.wechat.aff.affroam.q0 q0Var;
        i0 i0Var;
        m2.j("MicroMsg.BaseRoamTask", "Continue start Task, isConnected=" + this.f279939d + ", runnable=" + this.f279940e.f279960s, null);
        f0 f0Var = this.f279940e;
        if (!f0Var.f279960s) {
            f0Var.g(com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED, i0.f279969f);
            return;
        }
        if (this.f279939d) {
            f0Var.s();
            return;
        }
        f0Var.f279954m = 0;
        f0 f0Var2 = this.f279940e;
        synchronized (f0Var2.f279951j) {
            q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR;
            i0Var = i0.f279976p;
            f0Var2.g(q0Var, i0Var);
            f0Var2.r(q0Var);
            f0Var2.f279953l = i0Var;
        }
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(this.f279940e, q0Var, i0Var);
    }
}
