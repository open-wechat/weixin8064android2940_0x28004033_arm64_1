package ep1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class q2 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f222829d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a3 f222830e;

    public q2(b3 b3Var, a3 a3Var) {
        this.f222829d = b3Var;
        this.f222830e = a3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        b3 b3Var = this.f222829d;
        ViewGroup.LayoutParams layoutParams = b3Var.f222695i.getLayoutParams();
        layoutParams.height = -2;
        b3Var.f222695i.setLayoutParams(layoutParams);
        a3 a3Var = this.f222830e;
        if (a3Var != null && a3Var.Z && b3Var.O.getVisibility() == 0) {
            b3Var.f222695i.postDelayed(new p2(this), 50L);
        }
    }
}
