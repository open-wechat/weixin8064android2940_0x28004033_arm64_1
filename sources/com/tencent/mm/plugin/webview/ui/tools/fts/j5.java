package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* loaded from: classes3.dex */
public class j5 extends a5 {
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosAnimatorController", "search to init", null);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (this.f174332o[0][0] - this.f174320c >= 0.0f) {
            valueAnimatorOfFloat.addUpdateListener(this.f174340w);
        } else {
            valueAnimatorOfFloat.addUpdateListener(this.f174341x);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat);
        animatorSet.setDuration(300L);
        animatorSet.addListener(new i5(this));
        animatorSet.start();
    }
}
