package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;

/* loaded from: classes12.dex */
public final class zf implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostRemindLayout f125430d;

    public zf(FinderPostRemindLayout finderPostRemindLayout) {
        this.f125430d = finderPostRemindLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindLayout", "[onAnimationCancel]", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        xf xfVar = xf.f125315f;
        FinderPostRemindLayout finderPostRemindLayout = this.f125430d;
        finderPostRemindLayout.A = xfVar;
        int iOrdinal = finderPostRemindLayout.B.ordinal();
        if (iOrdinal == 1) {
            finderPostRemindLayout.f();
        } else if (iOrdinal != 2) {
            finderPostRemindLayout.d();
        } else {
            finderPostRemindLayout.b();
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindLayout", "[onAnimationEnd]", null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("FinderPostRemindLayout", "[onAnimationStart]", null);
    }
}
