package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes7.dex */
public class c6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m6 f93875d;

    public c6(m6 m6Var) {
        this.f93875d = m6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m6 m6Var = this.f93875d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = m6Var.f94025a.f93800s;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        m6Var.f94025a.f93800s.dismiss();
        m6Var.f94025a.f93800s = null;
    }
}
