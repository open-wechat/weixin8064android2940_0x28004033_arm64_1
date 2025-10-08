package com.tencent.mm.plugin.textstatus.ui;

import android.view.ViewGroup;
import android.widget.LinearLayout;

/* loaded from: classes3.dex */
public final class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t1 f164388d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayout f164389e;

    public v1(t1 t1Var, LinearLayout linearLayout) {
        this.f164388d = t1Var;
        this.f164389e = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t1 t1Var = this.f164388d;
        ViewGroup.LayoutParams layoutParams = t1Var.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            LinearLayout linearLayout = this.f164389e;
            layoutParams2.width = linearLayout.getWidth();
            layoutParams2.height = linearLayout.getHeight();
            t1Var.setLayoutParams(layoutParams2);
            linearLayout.getWidth();
            linearLayout.getHeight();
        }
    }
}
