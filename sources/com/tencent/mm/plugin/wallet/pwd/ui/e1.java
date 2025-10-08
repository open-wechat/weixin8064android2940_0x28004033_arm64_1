package com.tencent.mm.plugin.wallet.pwd.ui;

/* loaded from: classes10.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f168976d;

    /* renamed from: e */
    public final /* synthetic */ f1 f168977e;

    public e1(f1 f1Var, boolean z16) {
        this.f168977e = f1Var;
        this.f168976d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f168976d;
        f1 f1Var = this.f168977e;
        if (z16) {
            f1Var.f168982a.f168890e.fullScroll(130);
        } else {
            f1Var.f168982a.f168890e.fullScroll(33);
        }
    }
}
