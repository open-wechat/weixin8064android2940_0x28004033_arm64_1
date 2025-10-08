package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.ui.lk;

/* loaded from: classes13.dex */
public final class k3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ l3 f174461d;

    public k3(l3 l3Var) {
        this.f174461d = l3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        l3 l3Var = this.f174461d;
        View view = l3Var.f174492v;
        kotlin.jvm.internal.o.d(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        View view2 = l3Var.f174493w;
        kotlin.jvm.internal.o.d(view2);
        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        if (l3Var.f174477g == animation) {
            Context context = l3Var.f174471a;
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.width = lk.a(context, ((Integer) animatedValue).intValue());
            Context context2 = l3Var.f174471a;
            Object animatedValue2 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
            layoutParams4.width = lk.a(context2, ((Integer) animatedValue2).intValue());
        } else if (l3Var.f174478h == animation) {
            Context context3 = l3Var.f174471a;
            Object animatedValue3 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue3, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.height = lk.a(context3, ((Integer) animatedValue3).intValue());
            Context context4 = l3Var.f174471a;
            Object animatedValue4 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue4, "null cannot be cast to non-null type kotlin.Int");
            layoutParams4.height = lk.a(context4, ((Integer) animatedValue4).intValue());
        } else if (l3Var.f174479i == animation) {
            Context context5 = l3Var.f174471a;
            Object animatedValue5 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue5, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.topMargin = lk.a(context5, ((Integer) animatedValue5).intValue());
            Context context6 = l3Var.f174471a;
            Object animatedValue6 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue6, "null cannot be cast to non-null type kotlin.Int");
            layoutParams4.topMargin = lk.a(context6, ((Integer) animatedValue6).intValue());
        } else if (l3Var.f174480j == animation) {
            Context context7 = l3Var.f174471a;
            Object animatedValue7 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue7, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.rightMargin = lk.a(context7, ((Integer) animatedValue7).intValue());
            Context context8 = l3Var.f174471a;
            Object animatedValue8 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue8, "null cannot be cast to non-null type kotlin.Int");
            layoutParams4.rightMargin = lk.a(context8, ((Integer) animatedValue8).intValue());
        } else if (l3Var.f174481k == animation) {
            Context context9 = l3Var.f174471a;
            Object animatedValue9 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue9, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.bottomMargin = lk.a(context9, ((Integer) animatedValue9).intValue());
            Context context10 = l3Var.f174471a;
            Object animatedValue10 = animation.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue10, "null cannot be cast to non-null type kotlin.Int");
            layoutParams4.bottomMargin = lk.a(context10, ((Integer) animatedValue10).intValue());
        }
        View view3 = l3Var.f174492v;
        kotlin.jvm.internal.o.d(view3);
        view3.setLayoutParams(layoutParams2);
        View view4 = l3Var.f174493w;
        kotlin.jvm.internal.o.d(view4);
        view4.setLayoutParams(layoutParams4);
    }
}
