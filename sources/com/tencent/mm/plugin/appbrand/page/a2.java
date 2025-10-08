package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f81336d;

    public a2(x1 x1Var) {
        this.f81336d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 currentPageView;
        rd1.b bVar;
        x1 x1Var = this.f81336d;
        if (x1Var.f82138t1 || (currentPageView = x1Var.getCurrentPageView()) == null || (bVar = currentPageView.H) == null) {
            return;
        }
        currentPageView.V.d(bVar.getTop() + bVar.getMeasuredHeight());
    }
}
