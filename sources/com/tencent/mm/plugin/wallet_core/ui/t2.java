package com.tencent.mm.plugin.wallet_core.ui;

/* loaded from: classes10.dex */
public class t2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f170588d;

    /* renamed from: e */
    public final /* synthetic */ u2 f170589e;

    public t2(u2 u2Var, int i16) {
        this.f170589e = u2Var;
        this.f170588d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        u2 u2Var = this.f170589e;
        int visibility = u2Var.f170599a.f169911f.getVisibility();
        int i16 = this.f170588d;
        if (i16 != visibility) {
            u2Var.f170599a.f169911f.setVisibility(i16);
        }
    }
}
