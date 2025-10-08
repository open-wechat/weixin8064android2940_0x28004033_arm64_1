package com.tencent.mm.plugin.finder.activity.poi.uic;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes2.dex */
public final class n implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f96263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f96264e;

    public n(u0 u0Var, FrameLayout frameLayout) {
        this.f96263d = u0Var;
        this.f96264e = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        u0 u0Var = this.f96263d;
        AppBarLayout appBarLayout = u0Var.C;
        Object parent = appBarLayout != null ? appBarLayout.getParent() : null;
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        float y16 = (((View) parent).getY() + (u0Var.C != null ? r3.getHeight() : 0)) - this.f96264e.getHeight();
        Activity context = u0Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FrameLayout frameLayoutJ3 = ((n1) zVar.a((AppCompatActivity) context).a(n1.class)).J3();
        if (frameLayoutJ3 != null && !kotlin.jvm.internal.o.a(null, y16)) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayoutJ3.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.topMargin = (int) y16;
            frameLayoutJ3.setLayoutParams(layoutParams);
        }
        AppBarLayout appBarLayout2 = u0Var.C;
        if (appBarLayout2 == null || (viewTreeObserver = appBarLayout2.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}
