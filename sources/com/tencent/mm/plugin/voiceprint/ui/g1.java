package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public abstract class g1 {
    public static void a(View view, Context context, f1 f1Var) throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34626b8);
        animationLoadAnimation.setDuration(300L);
        animationLoadAnimation.setFillAfter(true);
        animationLoadAnimation.setRepeatCount(0);
        animationLoadAnimation.setAnimationListener(new c1(f1Var));
        view.startAnimation(animationLoadAnimation);
    }

    public static void b(View view, Context context, f1 f1Var) {
        float width = view.getWidth();
        view.getLocationInWindow(new int[2]);
        int i16 = (int) (r0[0] + width);
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, -i16, 1, 0.0f, 1, 0.0f);
        translateAnimation.setDuration(200L);
        translateAnimation.setStartOffset(0L);
        translateAnimation.setRepeatMode(-1);
        translateAnimation.setRepeatCount(0);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new b1(f1Var, i16, view));
        view.startAnimation(translateAnimation);
    }
}
