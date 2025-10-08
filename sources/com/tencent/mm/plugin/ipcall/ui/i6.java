package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes13.dex */
public class i6 implements i2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l6 f134399a;

    public i6(l6 l6Var) {
        this.f134399a = l6Var;
    }

    @Override // com.tencent.mm.plugin.ipcall.ui.i2
    public void a(boolean z16) {
        l6 l6Var = this.f134399a;
        if (z16) {
            if (l6Var.f134450x == null) {
                l6Var.f134431e.setVisibility(8);
            } else {
                l6Var.f134431e.setVisibility(4);
            }
            l6Var.f134431e.setVisibility(8);
            l6Var.f134430d.setVisibility(8);
            l6Var.f134427a.setText("");
            l6Var.f134428b.setText("");
            l6Var.f134436j.setVisibility(0);
        } else {
            if (l6Var.f134450x != null) {
                l6Var.f134431e.setVisibility(0);
                l6Var.f134430d.setVisibility(8);
            } else {
                l6Var.f134430d.setVisibility(0);
                l6Var.f134431e.setVisibility(8);
            }
            l6Var.h(l6Var.f134446t);
            l6Var.f134436j.setVisibility(4);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12057, 0, 0, 1, 0);
    }
}
