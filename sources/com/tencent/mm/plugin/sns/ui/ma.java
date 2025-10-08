package com.tencent.mm.plugin.sns.ui;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class ma {

    /* renamed from: a, reason: collision with root package name */
    public final AnimatorSet f159915a;

    /* renamed from: b, reason: collision with root package name */
    public final ka f159916b;

    public ma(WeakReference weakReference, String str) {
        ea eaVar = new ea(this);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f159915a = animatorSet;
        ka kaVar = new ka(weakReference);
        this.f159916b = kaVar;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        long j16 = 1000;
        valueAnimatorOfFloat.setDuration(j16);
        valueAnimatorOfFloat.setStartDelay(3000L);
        valueAnimatorOfFloat.addUpdateListener(new fa(this, kaVar, animatorSet));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setStartDelay(3500);
        valueAnimatorOfFloat2.setDuration(j16);
        valueAnimatorOfFloat2.addListener(eaVar);
        valueAnimatorOfFloat2.addUpdateListener(new ga(this, kaVar, animatorSet));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(j16);
        valueAnimatorOfFloat3.setStartDelay(10000L);
        valueAnimatorOfFloat3.addUpdateListener(new ha(this, kaVar, animatorSet));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.setDuration(j16);
        valueAnimatorOfFloat4.setStartDelay(10500);
        valueAnimatorOfFloat4.addUpdateListener(new ia(this, kaVar, animatorSet));
        valueAnimatorOfFloat4.addListener(eaVar);
        animatorSet.play(valueAnimatorOfFloat);
        animatorSet.play(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat3);
        animatorSet.play(valueAnimatorOfFloat4);
        animatorSet.addListener(new ja(this));
    }
}
