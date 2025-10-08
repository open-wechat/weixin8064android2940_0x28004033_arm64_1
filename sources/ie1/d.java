package ie1;

import android.animation.ValueAnimator;

/* loaded from: classes11.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ e f269475d;

    public d(e eVar) {
        this.f269475d = eVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) throws NumberFormatException {
        this.f269475d.f269476a.setRotation((float) Double.parseDouble(String.valueOf(valueAnimator.getAnimatedValue())));
    }
}
