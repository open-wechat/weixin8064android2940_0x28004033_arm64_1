package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class c8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e8 f148349d;

    public c8(e8 e8Var) {
        this.f148349d = e8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e8 e8Var = this.f148349d;
        RemittanceUI remittanceUI = e8Var.f148386a;
        int i16 = RemittanceUI.f148280n2;
        remittanceUI.t7();
        e8Var.f148386a.s7();
    }
}
