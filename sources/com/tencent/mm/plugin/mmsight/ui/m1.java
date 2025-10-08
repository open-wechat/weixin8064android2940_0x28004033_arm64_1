package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140570d;

    public m1(a2 a2Var) {
        this.f140570d = a2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a2 a2Var = this.f140570d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = a2Var.f140482o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        z1 z1Var = a2Var.f140483p;
        if (z1Var != null) {
            z1Var.b();
        }
    }
}
