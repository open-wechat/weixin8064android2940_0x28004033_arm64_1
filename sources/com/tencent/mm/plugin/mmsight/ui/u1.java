package com.tencent.mm.plugin.mmsight.ui;

/* loaded from: classes13.dex */
public class u1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v1 f140633d;

    public u1(v1 v1Var) {
        this.f140633d = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v1 v1Var = this.f140633d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = v1Var.f140637a.f140482o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        z1 z1Var = v1Var.f140637a.f140483p;
        if (z1Var != null) {
            z1Var.a();
        }
    }
}
