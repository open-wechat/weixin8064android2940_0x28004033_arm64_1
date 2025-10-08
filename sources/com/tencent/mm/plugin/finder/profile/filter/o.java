package com.tencent.mm.plugin.finder.profile.filter;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ FinderTopicFilterView f116459d;

    public o(FinderTopicFilterView finderTopicFilterView) {
        this.f116459d = finderTopicFilterView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        WxRecyclerView foldRecyclerView = this.f116459d.getFoldRecyclerView();
        if (foldRecyclerView != null) {
            Object animatedValue = anim.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = foldRecyclerView.getLayoutParams();
            layoutParams.height = iIntValue;
            foldRecyclerView.setLayoutParams(layoutParams);
        }
    }
}
