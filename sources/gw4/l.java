package gw4;

import android.animation.ValueAnimator;

/* loaded from: classes9.dex */
public class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ m f256670d;

    public l(m mVar) {
        this.f256670d = mVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        a aVar = this.f256670d.f256642e;
        if (aVar != null) {
            aVar.a(fFloatValue);
        }
    }
}
