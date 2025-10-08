package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f279997d;

    public n(f0 f0Var) {
        this.f279997d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.wechat.aff.affroam.q0 q0Var;
        i0 i0Var;
        f0 f0Var = this.f279997d;
        synchronized (f0Var.f279951j) {
            q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_PREPARING;
            i0Var = i0.f279969f;
            f0Var.g(q0Var, i0Var);
            f0Var.r(q0Var);
            f0Var.f279953l = i0Var;
        }
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(this.f279997d, q0Var, i0Var);
        this.f279997d.f279954m = 1;
        this.f279997d.j();
    }
}
