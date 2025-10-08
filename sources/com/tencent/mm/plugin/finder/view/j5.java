package com.tencent.mm.plugin.finder.view;

import android.animation.Animator;
import android.animation.AnimatorSet;

/* loaded from: classes3.dex */
public final class j5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f124421d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(FinderCommentFooter finderCommentFooter) {
        super(1);
        this.f124421d = finderCommentFooter;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AnimatorSet animatorSet = (AnimatorSet) obj;
        if (animatorSet != null) {
            FinderCommentFooter finderCommentFooter = this.f124421d;
            Animator animator = finderCommentFooter.F1;
            if (animator != null) {
                animator.cancel();
            }
            finderCommentFooter.F1 = animatorSet;
            animatorSet.start();
        }
        return oh5.f0.f319900a;
    }
}
