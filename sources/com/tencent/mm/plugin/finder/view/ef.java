package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class ef implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f124125d;

    public ef(FinderPopupBubbleView finderPopupBubbleView) {
        this.f124125d = finderPopupBubbleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        FinderPopupBubbleView finderPopupBubbleView = this.f124125d;
        ViewGroup.LayoutParams layoutParams = finderPopupBubbleView.getTopPlaceHolder().getLayoutParams();
        int topPlaceHolderHeight = (int) (finderPopupBubbleView.getTopPlaceHolderHeight() * fFloatValue);
        if (topPlaceHolderHeight < 1) {
            topPlaceHolderHeight = 1;
        }
        layoutParams.height = topPlaceHolderHeight;
        int rightPlaceHolderWidth = (int) (finderPopupBubbleView.getRightPlaceHolderWidth() * fFloatValue);
        finderPopupBubbleView.getRightPlaceHolder().getLayoutParams().width = rightPlaceHolderWidth >= 1 ? rightPlaceHolderWidth : 1;
        finderPopupBubbleView.getIcon().getLayoutParams().width = (int) (finderPopupBubbleView.getIconSize() * (fFloatValue < 0.67f ? 0.67f : fFloatValue));
        finderPopupBubbleView.getIcon().getLayoutParams().height = (int) (finderPopupBubbleView.getIconSize() * (fFloatValue >= 0.67f ? fFloatValue : 0.67f));
        ViewGroup.LayoutParams layoutParams2 = finderPopupBubbleView.getSubTitle().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.width = (int) (finderPopupBubbleView.f123534q * fFloatValue);
        marginLayoutParams.height = (int) (finderPopupBubbleView.f123535r * fFloatValue);
        marginLayoutParams.topMargin = (int) (finderPopupBubbleView.getSubTitleMarginTop() * fFloatValue);
        marginLayoutParams.bottomMargin = (int) (finderPopupBubbleView.getSubTitleMarginBottom() * fFloatValue);
        finderPopupBubbleView.getSubTitle().requestLayout();
    }
}
