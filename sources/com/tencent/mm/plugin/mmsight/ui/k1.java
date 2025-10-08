package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f140558d;

    public k1(l1 l1Var) {
        this.f140558d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f140558d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = l1Var.f140564e.f140482o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        z1 z1Var = l1Var.f140564e.f140483p;
        if (z1Var != null) {
            z1Var.b();
        }
    }
}
