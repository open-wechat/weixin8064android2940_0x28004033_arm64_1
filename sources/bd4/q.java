package bd4;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f14599e;

    public q(y yVar, View view) {
        this.f14598d = yVar;
        this.f14599e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f14599e;
        int measuredHeight = view.getMeasuredHeight();
        y yVar = this.f14598d;
        yVar.f14657m = measuredHeight;
        Animator animator = yVar.f14654j;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-yVar.f14657m, 0);
        View view2 = yVar.f14649e;
        if (view2 != null) {
            valueAnimatorOfInt.addUpdateListener(new o(view2, yVar));
        }
        valueAnimatorOfInt.addListener(new p(view, yVar));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (yVar.f14649e != null) {
            valueAnimatorOfFloat.addUpdateListener(new n(yVar));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfInt).with(valueAnimatorOfFloat);
        animatorSet.setDuration(300L);
        animatorSet.start();
        yVar.f14654j = animatorSet;
    }
}
