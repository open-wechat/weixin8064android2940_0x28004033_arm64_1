package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class v3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f170632d;

    /* renamed from: e */
    public final /* synthetic */ w3 f170633e;

    public v3(w3 w3Var, boolean z16) {
        this.f170633e = w3Var;
        this.f170632d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f170632d;
        w3 w3Var = this.f170633e;
        if (z16) {
            w3Var.f170727a.f169953n.fullScroll(130);
        } else {
            w3Var.f170727a.f169953n.fullScroll(33);
        }
    }
}
