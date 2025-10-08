package com.tencent.mm.plugin.finder.live.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;

/* loaded from: classes3.dex */
public final class q6 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFloatContainer f110233d;

    public q6(FinderLiveFloatContainer finderLiveFloatContainer) {
        this.f110233d = finderLiveFloatContainer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110233d;
        int i16 = finderLiveFloatContainer.f109521r;
        finderLiveFloatContainer.getClass();
        if (i16 == 0) {
            finderLiveFloatContainer.setTranslationX(finderLiveFloatContainer.f109516m);
            Drawable drawable = finderLiveFloatContainer.B;
        } else {
            finderLiveFloatContainer.setTranslationX(finderLiveFloatContainer.f109515i);
            Drawable drawable2 = finderLiveFloatContainer.B;
        }
        di5.a onAnimCallback = finderLiveFloatContainer.getOnAnimCallback();
        if (onAnimCallback != null) {
            onAnimCallback.invoke();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderLiveFloatContainer finderLiveFloatContainer = this.f110233d;
        int i16 = finderLiveFloatContainer.f109521r;
        finderLiveFloatContainer.getClass();
        finderLiveFloatContainer.setBackground(i16 == 0 ? finderLiveFloatContainer.B : finderLiveFloatContainer.A);
        di5.a onAnimCallback = finderLiveFloatContainer.getOnAnimCallback();
        if (onAnimCallback != null) {
            onAnimCallback.invoke();
        }
    }
}
