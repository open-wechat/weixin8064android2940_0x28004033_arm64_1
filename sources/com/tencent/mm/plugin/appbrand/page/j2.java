package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public final class j2 extends RelativeLayout implements qe1.q {

    /* renamed from: d */
    public final /* synthetic */ x1 f81678d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(x1 x1Var, Context context) {
        super(context);
        this.f81678d = x1Var;
    }

    public void a(qe1.t tVar, boolean z16) {
        FrameLayout frameLayout;
        x1 x1Var = this.f81678d;
        if (x1Var.f82138t1 || (frameLayout = x1Var.f82132l1) == null || !(frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) x1Var.f82132l1.getLayoutParams();
        if (layoutParams.getRule(2) != x1Var.f82142x0.getId()) {
            layoutParams.addRule(2, x1Var.f82142x0.getId());
            layoutParams.removeRule(12);
            x1Var.f82132l1.requestLayout();
        }
    }
}
