package com.tencent.mm.plugin.finder.viewmodel.component;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* loaded from: classes2.dex */
public final class rh extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ sh f127668d;

    public rh(sh shVar) {
        this.f127668d = shVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        sh shVar = this.f127668d;
        if (shVar.Q.getVisibility() == 0) {
            AnimatorSet animatorSet = shVar.R;
            if (animatorSet != null) {
                animatorSet.setStartDelay(300L);
            }
            AnimatorSet animatorSet2 = shVar.R;
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }
    }
}
