package com.tencent.mm.plugin.finder.feed;

import android.animation.ValueAnimator;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes9.dex */
public final class xe implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze f105213d;

    public xe(ze zeVar) {
        this.f105213d = zeVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        ze zeVar = this.f105213d;
        int iJ3 = zeVar.J3(60);
        float animatedFraction = it.getAnimatedFraction();
        RoundCornerRelativeLayout roundCornerRelativeLayout = zeVar.I;
        if (roundCornerRelativeLayout == null) {
            kotlin.jvm.internal.o.o("bottomAreaJumpGroup");
            throw null;
        }
        float f16 = iJ3;
        roundCornerRelativeLayout.setTranslationY((animatedFraction * f16) - f16);
    }
}
