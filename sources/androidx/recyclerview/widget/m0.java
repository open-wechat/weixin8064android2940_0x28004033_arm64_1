package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* loaded from: classes14.dex */
public class m0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ n0 f7830d;

    public m0(n0 n0Var) {
        this.f7830d = n0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        n0 n0Var = this.f7830d;
        n0Var.f7838f.setAlpha(iFloatValue);
        n0Var.f7839g.setAlpha(iFloatValue);
        n0Var.f7854y.invalidate();
    }
}
