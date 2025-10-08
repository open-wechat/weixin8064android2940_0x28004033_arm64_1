package fd;

import android.animation.ValueAnimator;

/* loaded from: classes8.dex */
public class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final int f227820d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f227821e;

    public c(e eVar) {
        this.f227821e = eVar;
        this.f227820d = eVar.a();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        e eVar = this.f227821e;
        if (fFloatValue == 1.0f) {
            eVar.f227825a.setVisibility(8);
        } else {
            eVar.f227825a.h(((Float) valueAnimator.getAnimatedValue()).floatValue() * this.f227820d);
            eVar.f227825a.requestLayout();
        }
    }
}
