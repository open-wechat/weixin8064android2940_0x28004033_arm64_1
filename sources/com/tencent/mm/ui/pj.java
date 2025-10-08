package com.tencent.mm.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;

/* loaded from: classes9.dex */
public class pj implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f196358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f196359e;

    public pj(View view, View view2) {
        this.f196358d = view;
        this.f196359e = view2;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        View view2 = this.f196358d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
        oj.f196301a.set(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        View view3 = this.f196359e;
        view3.setPadding(view3.getPaddingLeft(), view3.getPaddingTop(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        return view2.onApplyWindowInsets(windowInsets);
    }
}
