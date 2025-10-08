package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class u5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v5 f148668d;

    public u5(v5 v5Var) {
        this.f148668d = v5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemittanceDetailUI remittanceDetailUI = this.f148668d.f148679d.f148694c;
        if (remittanceDetailUI.V1) {
            remittanceDetailUI.V1 = false;
        } else {
            remittanceDetailUI.T6(0);
        }
    }
}
