package com.tencent.mm.plugin.finder.search;

import android.animation.Animator;

/* loaded from: classes6.dex */
public final class s5 implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ t5 f118420d;

    public s5(t5 t5Var) {
        this.f118420d = t5Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "onAnimationCancel", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "onAnimationEnd", null);
        this.f118420d.f118446g.setVisibility(8);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "onAnimationRepeat", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SearchSuggestion", "onAnimationStart", null);
    }
}
