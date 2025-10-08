package wd1;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.RatingBar;

/* loaded from: classes8.dex */
public class x0 implements RatingBar.OnRatingBarChangeListener {

    /* renamed from: a */
    public final /* synthetic */ c1 f390772a;

    public x0(c1 c1Var) {
        this.f390772a = c1Var;
    }

    @Override // android.widget.RatingBar.OnRatingBarChangeListener
    public void onRatingChanged(RatingBar ratingBar, float f16, boolean z16) {
        c1 c1Var = this.f390772a;
        if (c1Var.f390611b) {
            c1Var.k((int) f16);
            if (f16 < 1.0f) {
                c1Var.f390620k.setRating(1.0f);
                return;
            }
            return;
        }
        c1Var.f390611b = true;
        c1Var.k((int) f16);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1Var.f390619j, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.addListener(new l0(c1Var));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1Var.f390622m, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.addListener(new m0(c1Var));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c1Var.f390621l, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.addListener(new n0(c1Var));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(c1Var.f390623n, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat4.addListener(new o0(c1Var));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet2.setDuration(200L);
        animatorSet2.setInterpolator(new AccelerateInterpolator());
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        animatorSet3.start();
    }
}
