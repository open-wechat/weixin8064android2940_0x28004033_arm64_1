package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public final class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f148731d;

    public z2(f3 f3Var) {
        this.f148731d = f3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailReceiveAccountInfoAdapter", "need refresh item", null);
        f3 f3Var = this.f148731d;
        f3Var.notifyItemRangeChanged(0, f3Var.getItemCount(), Boolean.TRUE);
    }
}
