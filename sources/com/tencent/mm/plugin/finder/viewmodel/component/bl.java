package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class bl extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f125873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fl f125874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f125875f;

    public bl(View view, fl flVar, FrameLayout frameLayout) {
        this.f125873d = view;
        this.f125874e = flVar;
        this.f125875f = frameLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationX;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator startDelay;
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f125873d;
        ViewPropertyAnimator updateListener = view.animate().alpha(0.0f).setUpdateListener(null);
        FrameLayout frameLayout = this.f125875f;
        fl flVar = this.f125874e;
        updateListener.setListener(new al(frameLayout, view, flVar)).setDuration(250L).setStartDelay(3000L).start();
        View viewFindViewById = flVar.findViewById(R.id.nzm);
        if (viewFindViewById == null || (viewPropertyAnimatorAnimate = viewFindViewById.animate()) == null || (viewPropertyAnimatorTranslationX = viewPropertyAnimatorAnimate.translationX(0.0f)) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorTranslationX.alpha(0.5f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(250L)) == null || (startDelay = duration.setStartDelay(3000L)) == null) {
            return;
        }
        startDelay.start();
    }
}
