package gw4;

import android.animation.ValueAnimator;

/* loaded from: classes9.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ j f256664d;

    public i(j jVar) {
        this.f256664d = jVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f256664d.f256642e.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
