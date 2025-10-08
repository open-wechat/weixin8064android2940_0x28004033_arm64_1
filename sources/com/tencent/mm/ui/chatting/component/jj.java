package com.tencent.mm.ui.chatting.component;

import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes7.dex */
public final class jj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TranslateControllerView f187624d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(TranslateControllerView translateControllerView) {
        super(0);
        this.f187624d = translateControllerView;
    }

    @Override // di5.a
    public Object invoke() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new DecelerateInterpolator());
        valueAnimator.setDuration(200L);
        valueAnimator.addUpdateListener(new ij(this.f187624d));
        return valueAnimator;
    }
}
