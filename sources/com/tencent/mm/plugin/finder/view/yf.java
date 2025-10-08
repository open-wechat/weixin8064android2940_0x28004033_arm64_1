package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes12.dex */
public final class yf implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostRemindLayout f125370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f125371e;

    public yf(FinderPostRemindLayout finderPostRemindLayout, int i16) {
        this.f125370d = finderPostRemindLayout;
        this.f125371e = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        float animatedFraction = animation.getAnimatedFraction();
        FinderPostRemindLayout finderPostRemindLayout = this.f125370d;
        finderPostRemindLayout.e((int) (finderPostRemindLayout.f123587o + ((finderPostRemindLayout.f123588p - r1) * animatedFraction)), (int) (finderPostRemindLayout.f123589q + ((finderPostRemindLayout.f123590r - r2) * animatedFraction)));
        int i16 = finderPostRemindLayout.f123591s;
        int i17 = finderPostRemindLayout.f123592t;
        float f16 = i16 + ((i17 - i16) * animatedFraction);
        int i18 = finderPostRemindLayout.f123593u;
        int i19 = finderPostRemindLayout.f123596x;
        int i26 = (int) f16;
        FrameLayout frameLayout = finderPostRemindLayout.f123580e;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = i26;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = i26;
        layoutParams2.setMarginStart((int) (i18 + ((i19 - i18) * animatedFraction)));
        frameLayout.setLayoutParams(layoutParams2);
        finderPostRemindLayout.f123581f.setStrokeWidth(i19 + ((finderPostRemindLayout.f123598z - i19) * animatedFraction));
        int i27 = finderPostRemindLayout.f123594v;
        int i28 = finderPostRemindLayout.f123595w;
        finderPostRemindLayout.setTipsLayoutMargin((int) (i27 + ((i28 - i27) * animatedFraction)));
        finderPostRemindLayout.f123583h.setTextSize(1, 15.0f - (1.0f * animatedFraction));
        finderPostRemindLayout.f123584i.setHeight((int) (this.f125371e + ((0 - r4) * animatedFraction)));
        float f17 = i27 + ((i28 - i27) * animatedFraction);
        float f18 = finderPostRemindLayout.f123597y + ((i18 - r2) * animatedFraction);
        float f19 = i17 + ((i19 - i17) * animatedFraction);
        WeImageView weImageView = finderPostRemindLayout.f123585m;
        ViewGroup.LayoutParams layoutParams3 = weImageView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        ((ViewGroup.MarginLayoutParams) layoutParams4).width = (int) f17;
        ((ViewGroup.MarginLayoutParams) layoutParams4).height = (int) f18;
        layoutParams4.setMarginEnd((int) f19);
        weImageView.setLayoutParams(layoutParams4);
    }
}
