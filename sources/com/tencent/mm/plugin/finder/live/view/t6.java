package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class t6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFloatContainer f110292d;

    public t6(FinderLiveFloatContainer finderLiveFloatContainer) {
        this.f110292d = finderLiveFloatContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110292d;
        finderLiveFloatContainer.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = finderLiveFloatContainer.getDefaultTranslationY();
        ViewGroup.LayoutParams layoutParams2 = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(0);
        finderLiveFloatContainer.setTranslationX(nk.b(finderLiveFloatContainer.getContext()).x / 2);
        finderLiveFloatContainer.setBackground(finderLiveFloatContainer.B);
        finderLiveFloatContainer.getClass();
        finderLiveFloatContainer.f109521r = 0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110292d;
        finderLiveFloatContainer.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = finderLiveFloatContainer.getDefaultTranslationY();
        ViewGroup.LayoutParams layoutParams2 = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(0);
        finderLiveFloatContainer.setTranslationX(nk.b(finderLiveFloatContainer.getContext()).x / 2);
        finderLiveFloatContainer.setBackground(finderLiveFloatContainer.B);
        finderLiveFloatContainer.getClass();
        finderLiveFloatContainer.f109521r = 0;
    }
}
