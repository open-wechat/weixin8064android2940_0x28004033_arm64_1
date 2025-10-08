package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f140515d;

    public e1(f1 f1Var) {
        this.f140515d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f140515d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = f1Var.f140532d.f140564e.f140482o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        z1 z1Var = f1Var.f140532d.f140564e.f140483p;
        if (z1Var != null) {
            z1Var.b();
        }
    }
}
