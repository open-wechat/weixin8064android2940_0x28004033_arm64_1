package vq0;

import android.animation.ValueAnimator;

/* loaded from: classes6.dex */
public class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ g f385397d;

    public e(g gVar) {
        this.f385397d = gVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        g gVar = this.f385397d;
        i iVar = gVar.f385405c;
        float f16 = iVar.f385425o;
        float f17 = iVar.f385424n;
        iVar.f385426p = Math.max(Math.min(((f16 - f17) * iVar.f385427q) + f17 + (iVar.f385428r * fFloatValue), f16), f17);
        gVar.invalidateSelf();
    }
}
