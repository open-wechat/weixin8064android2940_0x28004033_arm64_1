package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class jd implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedMegaVideoBtnAnimUIC f126763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f126764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f126765f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f126766g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f126767h;

    public jd(FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC, View view, View view2, int i16, int i17) {
        this.f126763d = finderFeedMegaVideoBtnAnimUIC;
        this.f126764e = view;
        this.f126765f = view2;
        this.f126766g = i16;
        this.f126767h = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator anim) {
        kotlin.jvm.internal.o.g(anim, "anim");
        float animatedFraction = anim.getAnimatedFraction();
        FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = this.f126763d;
        float f16 = finderFeedMegaVideoBtnAnimUIC.f125525f;
        View view = this.f126764e;
        View view2 = this.f126765f;
        view2.getLayoutParams().width = (int) (f16 + ((view.getWidth() - finderFeedMegaVideoBtnAnimUIC.f125525f) * animatedFraction));
        view2.requestLayout();
        view2.setBackgroundColor(FinderFeedMegaVideoBtnAnimUIC.B3(finderFeedMegaVideoBtnAnimUIC, animatedFraction, this.f126766g, this.f126767h));
        if (animatedFraction > 0.5f) {
            ((TextView) view.findViewById(R.id.iqr)).setAlpha((animatedFraction - 0.5f) * 2);
        }
    }
}
