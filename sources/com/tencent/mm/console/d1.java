package com.tencent.mm.console;

/* loaded from: classes6.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b1 f61718d;

    public d1(b1 b1Var) {
        this.f61718d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f61718d.f61712d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
