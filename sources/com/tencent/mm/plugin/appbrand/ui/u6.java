package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes7.dex */
public class u6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v6 f85019d;

    public u6(v6 v6Var) {
        this.f85019d = v6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v6 v6Var = this.f85019d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = v6Var.f85047b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        v6Var.a();
    }
}
