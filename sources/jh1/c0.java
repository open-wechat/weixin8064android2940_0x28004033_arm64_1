package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f279922d;

    public c0(f0 f0Var) {
        this.f279922d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.wechat.aff.affroam.q0 q0Var;
        i0 i0Var;
        f0 f0Var = this.f279922d;
        synchronized (f0Var.f279951j) {
            q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED;
            i0Var = i0.f279969f;
            f0Var.g(q0Var, i0Var);
            f0Var.f279953l = i0Var;
            f0Var.r(q0Var);
        }
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(this.f279922d, q0Var, i0Var);
    }
}
