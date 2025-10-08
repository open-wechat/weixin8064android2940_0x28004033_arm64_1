package com.tencent.mm.plugin.account.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* loaded from: classes11.dex */
public abstract class WelcomeView extends LinearLayout {
    public WelcomeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void a(View view, long j16) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setInterpolator(new LinearInterpolator());
        alphaAnimation.setDuration(j16);
        alphaAnimation.setAnimationListener(new bj(this));
        view.startAnimation(alphaAnimation);
    }
}
