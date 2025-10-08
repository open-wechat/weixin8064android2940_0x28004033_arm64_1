package ix2;

import android.animation.ValueAnimator;

/* loaded from: classes7.dex */
public class y0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ z0 f274975d;

    public y0(z0 z0Var) {
        this.f274975d = z0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        f1 f1Var = this.f274975d.f274977d.f274888d;
        f1Var.f274907e.update(f1Var.f274916n, iIntValue, -1, -1);
    }
}
