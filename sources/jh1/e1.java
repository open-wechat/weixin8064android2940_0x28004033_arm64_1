package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f279938d;

    public e1(j0 j0Var) {
        this.f279938d = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        j0 j0Var = this.f279938d;
        oh5.l lVarD = j0Var.d();
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(j0Var, (com.tencent.wechat.aff.affroam.q0) lVarD.f319907d, (i0) lVarD.f319908e);
    }
}
