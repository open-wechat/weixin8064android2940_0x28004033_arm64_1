package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f82180d;

    public y1(x1 x1Var) {
        this.f82180d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        x1 x1Var = this.f82180d;
        if (x1Var.f82138t1 || x1Var.getCurrentPageView() == null || x1Var.f82137s1 || !"top".equals(x1Var.f82142x0.getPosition()) || !(x1Var.f82142x0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) x1Var.f82142x0.getLayoutParams();
        rd1.b bVar = x1Var.getCurrentPageView().H;
        int top = bVar.getTop() + bVar.getMeasuredHeight();
        if (marginLayoutParams.topMargin != top) {
            marginLayoutParams.topMargin = top;
            x1Var.f82142x0.setLayoutParams(marginLayoutParams);
            x1Var.post(new z1(x1Var));
        }
        p5 currentPageView = x1Var.getCurrentPageView();
        int measuredHeight = x1Var.f82142x0.getMeasuredHeight();
        if (!currentPageView.f81885y1 && (currentPageView.G.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) currentPageView.G.getLayoutParams();
            if (marginLayoutParams2.bottomMargin != measuredHeight) {
                marginLayoutParams2.bottomMargin = measuredHeight;
                currentPageView.G.setLayoutParams(marginLayoutParams2);
            }
        }
    }
}
