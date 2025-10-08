package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;

/* loaded from: classes.dex */
public final class r6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w7 f110912d;

    public r6(w7 w7Var) {
        this.f110912d = w7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w7 w7Var = this.f110912d;
        View view = w7Var.f111038u;
        if (view != null) {
            view.setEnabled(true);
        }
        View view2 = w7Var.f111038u;
        if (view2 != null) {
            view2.setOnClickListener(new q6(w7Var));
        }
    }
}
