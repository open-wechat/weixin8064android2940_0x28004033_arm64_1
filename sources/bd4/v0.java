package bd4;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes3.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f14620d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f14621e;

    public v0(z0 z0Var, View view) {
        this.f14620d = z0Var;
        this.f14621e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f14621e;
        int measuredHeight = view.getMeasuredHeight();
        z0 z0Var = this.f14620d;
        z0Var.f14657m = measuredHeight;
        Animator animator = z0Var.f14654j;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-z0Var.f14657m, 0);
        View view2 = z0Var.f14649e;
        if (view2 != null) {
            valueAnimatorOfInt.addUpdateListener(new t0(view2, z0Var));
        }
        valueAnimatorOfInt.addListener(new u0(view, z0Var));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        z0Var.f14654j = valueAnimatorOfInt;
    }
}
