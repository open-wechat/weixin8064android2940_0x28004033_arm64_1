package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f279999d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f280000e;

    public o(f0 f0Var, com.tencent.wechat.aff.affroam.q0 q0Var) {
        this.f279999d = f0Var;
        this.f280000e = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        i0 i0Var;
        f0 f0Var = this.f279999d;
        Object obj = f0Var.f279951j;
        com.tencent.wechat.aff.affroam.q0 q0Var = this.f280000e;
        synchronized (obj) {
            kotlin.jvm.internal.o.d(q0Var);
            i0Var = i0.f279969f;
            f0Var.g(q0Var, i0Var);
            f0Var.r(q0Var);
            f0Var.f279953l = i0Var;
        }
        com.tencent.mm.plugin.backup.roambackup.q0 q0Var2 = com.tencent.mm.plugin.backup.roambackup.q0.f87256a;
        f0 f0Var2 = this.f279999d;
        com.tencent.wechat.aff.affroam.q0 state = this.f280000e;
        kotlin.jvm.internal.o.f(state, "$state");
        q0Var2.o(f0Var2, state, i0Var);
    }
}
