package jn2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f281425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimatorSet f281426e;

    public g(j jVar, AnimatorSet animatorSet) {
        this.f281425d = jVar;
        this.f281426e = animatorSet;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        if (this.f281425d.f281434b.getVisibility() == 0) {
            AnimatorSet animatorSet = this.f281426e;
            animatorSet.setStartDelay(300L);
            animatorSet.start();
        }
    }
}
