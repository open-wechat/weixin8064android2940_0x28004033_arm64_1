package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes6.dex */
public final class j1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public int f177180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f177181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Configuration f177182f;

    public j1(m1 m1Var, Configuration configuration) {
        this.f177181e = m1Var;
        this.f177182f = configuration;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view;
        ViewTreeObserver viewTreeObserver;
        ViewGroup.LayoutParams layoutParams;
        m1 m1Var = this.f177181e;
        View view2 = m1Var.f341334h;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            layoutParams.height = m1Var.x();
            View view3 = m1Var.f341334h;
            if (view3 != null) {
                view3.setLayoutParams(layoutParams);
            }
        }
        View view4 = m1Var.f341333g;
        if (view4 != null) {
            view4.post(new b1(m1Var, this.f177182f));
        }
        m1Var.w();
        int i16 = this.f177180d + 1;
        this.f177180d = i16;
        if (i16 < 2 || (view = m1Var.f341333g) == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
