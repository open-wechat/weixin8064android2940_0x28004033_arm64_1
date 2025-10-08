package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class s6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f110273d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFloatContainer f110274e;

    public s6(di5.a aVar, FinderLiveFloatContainer finderLiveFloatContainer) {
        this.f110273d = aVar;
        this.f110274e = finderLiveFloatContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        di5.a aVar = this.f110273d;
        if (aVar != null) {
            aVar.invoke();
        }
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110274e;
        ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = finderLiveFloatContainer.getDefaultTranslationY();
        finderLiveFloatContainer.getClass();
        finderLiveFloatContainer.f109521r = 0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        di5.a aVar = this.f110273d;
        if (aVar != null) {
            aVar.invoke();
        }
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110274e;
        ViewGroup.LayoutParams layoutParams = finderLiveFloatContainer.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = finderLiveFloatContainer.getDefaultTranslationY();
        finderLiveFloatContainer.getClass();
        finderLiveFloatContainer.f109521r = 0;
    }
}
