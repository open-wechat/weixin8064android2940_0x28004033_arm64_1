package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* loaded from: classes13.dex */
public class b1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ c1 f7647d;

    public b1(c1 c1Var) {
        this.f7647d = c1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f7647d.f7680s = valueAnimator.getAnimatedFraction();
    }
}
