package com.tencent.mm.plugin.setting.ui.setting;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.view.View;

/* loaded from: classes8.dex */
public class ti implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f152039d;

    public ti(ui uiVar, View view) {
        this.f152039d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        int color = com.tencent.mm.ui.oj.C() ? Color.parseColor("#191919") : -1;
        int color2 = Color.parseColor("#E5E5E5");
        if (com.tencent.mm.ui.oj.C()) {
            color2 = Color.parseColor("#303030");
        }
        int[] iArr = {color, color2, color};
        View view = this.f152039d;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view, "backgroundColor", iArr);
        objectAnimatorOfInt.setDuration(1160L);
        objectAnimatorOfInt.setEvaluator(new ArgbEvaluator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfInt);
        animatorSet.start();
        view.sendAccessibilityEvent(8);
    }
}
