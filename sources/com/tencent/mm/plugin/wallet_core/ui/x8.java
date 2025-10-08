package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class x8 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f170764d;

    /* renamed from: e */
    public final /* synthetic */ y8 f170765e;

    public x8(y8 y8Var, boolean z16) {
        this.f170765e = y8Var;
        this.f170764d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f170764d;
        y8 y8Var = this.f170765e;
        if (z16) {
            y8Var.f170781a.f170067h.fullScroll(130);
        } else {
            y8Var.f170781a.f170067h.fullScroll(33);
        }
    }
}
