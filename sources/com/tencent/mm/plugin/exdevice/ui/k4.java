package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l4 f93999d;

    public k4(l4 l4Var) {
        this.f93999d = l4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f93999d.f94010a.A;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
