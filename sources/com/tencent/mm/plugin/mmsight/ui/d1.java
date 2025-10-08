package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f140511d;

    public d1(f1 f1Var) {
        this.f140511d = f1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f1 f1Var = this.f140511d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = f1Var.f140532d.f140564e.f140482o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        z1 z1Var = f1Var.f140532d.f140564e.f140483p;
        if (z1Var != null) {
            z1Var.a();
        }
    }
}
