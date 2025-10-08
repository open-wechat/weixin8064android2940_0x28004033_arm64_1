package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f93980d;

    public j1(k1 k1Var) {
        this.f93980d = k1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k1 k1Var = this.f93980d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = k1Var.f93996a.f93677n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        tw4.e1.B(k1Var.f93996a.getContext(), k1Var.f93996a.getContext().getString(R.string.c1z), "", k1Var.f93996a.getContext().getString(R.string.c2t), "", false, new i1(this), null).show();
    }
}
