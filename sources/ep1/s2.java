package ep1;

import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public class s2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f222838d;

    public s2(b3 b3Var) {
        this.f222838d = b3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f222838d.f222687e.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
