package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes3.dex */
public class h5 extends a5 {
    public void a(z4 z4Var) {
        if (z4Var == this.f174334q) {
            return;
        }
        int iOrdinal = z4Var.ordinal();
        View view = this.f174329l;
        float[][] fArr = this.f174332o;
        if (iOrdinal == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosAnimatorController", "searchToInit", null);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            if (fArr[0][0] - this.f174320c >= 0.0f) {
                valueAnimatorOfFloat.addUpdateListener(this.f174340w);
            } else {
                valueAnimatorOfFloat.addUpdateListener(this.f174341x);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.setDuration(300L);
            animatorSet.addListener(new f5(this));
            animatorSet.start();
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (fArr[0][0] - this.f174320c >= 0.0f) {
            valueAnimatorOfFloat2.addUpdateListener(this.f174338u);
        } else {
            valueAnimatorOfFloat2.addUpdateListener(this.f174339v);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(valueAnimatorOfFloat2, objectAnimatorOfFloat2);
        animatorSet2.setInterpolator(new DecelerateInterpolator());
        animatorSet2.setDuration(300L);
        animatorSet2.addListener(new g5(this));
        animatorSet2.start();
    }
}
