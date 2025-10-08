package com.tencent.mm.plugin.remittance.ui;

/* loaded from: classes10.dex */
public class f8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g8 f148414d;

    public f8(g8 g8Var) {
        this.f148414d = g8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g8 g8Var = this.f148414d;
        RemittanceUI remittanceUI = g8Var.f148423a;
        int i16 = RemittanceUI.f148280n2;
        remittanceUI.t7();
        g8Var.f148423a.s7();
    }
}
