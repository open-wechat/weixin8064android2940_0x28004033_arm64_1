package com.tencent.mm.vfs;

import com.tencent.wcdb.support.CancellationSignal;

/* loaded from: classes10.dex */
public final class z1 implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f199951a;

    public z1(w1 w1Var) {
        this.f199951a = w1Var;
    }

    @Override // com.tencent.wcdb.support.CancellationSignal.OnCancelListener
    public final void onCancel() {
        w1 w1Var = this.f199951a;
        synchronized (w1Var) {
            long j16 = w1Var.f199907d;
            if (j16 != 0) {
                FastList.cancel(j16, true);
            }
        }
    }
}
