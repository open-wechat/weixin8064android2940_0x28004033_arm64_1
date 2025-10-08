package rv2;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class b2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f349765d;

    public b2(d2 d2Var) {
        this.f349765d = d2Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f349765d.d((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
