package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f140552d;

    public j1(l1 l1Var) {
        this.f140552d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f140552d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = l1Var.f140564e.f140482o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        z1 z1Var = l1Var.f140564e.f140483p;
        if (z1Var != null) {
            z1Var.a();
        }
    }
}
