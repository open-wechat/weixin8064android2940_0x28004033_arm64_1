package ep1;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public class r2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f222835d;

    public r2(b3 b3Var) {
        this.f222835d = b3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f222835d.f222695i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
