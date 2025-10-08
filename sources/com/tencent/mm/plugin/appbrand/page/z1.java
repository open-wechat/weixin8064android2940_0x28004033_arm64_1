package com.tencent.mm.plugin.appbrand.page;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: classes8.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f82203d;

    public z1(x1 x1Var) {
        this.f82203d = x1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        WeakHashMap weakHashMap = g4.o1.f235921a;
        x1 x1Var = this.f82203d;
        if (g4.a1.b(x1Var) && (x1Var.f82142x0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && ((ViewGroup.MarginLayoutParams) x1Var.f82142x0.getLayoutParams()).topMargin != x1Var.f82142x0.getTop()) {
            x1Var.f82142x0.requestLayout();
        }
    }
}
