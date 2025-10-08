package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f279966d;

    public g1(g0 g0Var) {
        this.f279966d = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        g0 g0Var = this.f279966d;
        g0Var.d();
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(g0Var, com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_INITED, i0.f279969f);
    }
}
