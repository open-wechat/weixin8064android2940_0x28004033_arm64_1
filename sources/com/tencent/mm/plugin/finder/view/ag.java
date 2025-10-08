package com.tencent.mm.plugin.finder.view;

import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes12.dex */
public final class ag extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPostRemindLayout f123805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(FinderPostRemindLayout finderPostRemindLayout) {
        super(0);
        this.f123805d = finderPostRemindLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderPostRemindLayout finderPostRemindLayout = this.f123805d;
        int measuredHeight = finderPostRemindLayout.f123584i.getMeasuredHeight();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new yf(finderPostRemindLayout, measuredHeight));
        valueAnimatorOfFloat.addListener(new zf(finderPostRemindLayout));
        valueAnimatorOfFloat.start();
        return oh5.f0.f319900a;
    }
}
