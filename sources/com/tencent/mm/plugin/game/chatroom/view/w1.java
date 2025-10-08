package com.tencent.mm.plugin.game.chatroom.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes9.dex */
public class w1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f130926d;

    public w1(y1 y1Var) {
        this.f130926d = y1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        y1 y1Var = this.f130926d;
        ViewGroup.LayoutParams layoutParams = y1Var.f130953d.f130539p.getLayoutParams();
        layoutParams.width = iIntValue;
        y1Var.f130953d.f130539p.setLayoutParams(layoutParams);
        y1Var.f130953d.f130539p.setAlpha(iIntValue / r0.f130549z);
    }
}
