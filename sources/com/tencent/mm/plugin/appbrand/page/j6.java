package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f81686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f81687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p5 f81688f;

    public j6(p5 p5Var, Context context, View view) {
        this.f81688f = p5Var;
        this.f81686d = context;
        this.f81687e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f81686d;
        p5 p5Var = this.f81688f;
        p5Var.F = new t6(p5Var, context);
        View viewG0 = p5Var.G0(p5Var.F);
        w6 w6VarY0 = p5Var.Y0();
        View view = this.f81687e;
        RelativeLayout.LayoutParams layoutParamsR = w6VarY0.r(view, viewG0);
        if (viewG0 != null) {
            p5Var.F.addView(view, r0.getChildCount() - 1, layoutParamsR);
        } else {
            p5Var.F.addView(view, layoutParamsR);
        }
        p5Var.Y0().A(view);
    }
}
