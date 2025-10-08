package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f279990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f279991e;

    public j(f0 f0Var, i0 i0Var) {
        this.f279990d = f0Var;
        this.f279991e = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        com.tencent.wechat.aff.affroam.q0 q0Var;
        f0 f0Var = this.f279990d;
        Object obj = f0Var.f279951j;
        i0 i0Var = this.f279991e;
        synchronized (obj) {
            q0Var = com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR;
            f0Var.g(q0Var, i0Var);
            f0Var.r(q0Var);
            kotlin.jvm.internal.o.g(i0Var, "<set-?>");
            f0Var.f279953l = i0Var;
        }
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(this.f279990d, q0Var, this.f279991e);
    }
}
