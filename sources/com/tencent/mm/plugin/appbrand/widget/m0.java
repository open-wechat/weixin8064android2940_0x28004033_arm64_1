package com.tencent.mm.plugin.appbrand.widget;

import android.view.View;
import android.view.WindowInsets;
import g4.o1;
import g4.x0;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public class m0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f86496d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f86497e;

    public m0(n0 n0Var, View view) {
        this.f86496d = n0Var;
        this.f86497e = view;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        n0 n0Var = this.f86496d;
        n0Var.getClass();
        n0Var.f86511a.set(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        WeakHashMap weakHashMap = o1.f235921a;
        x0.k(view);
        return this.f86497e == view ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }
}
