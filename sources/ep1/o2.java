package ep1;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* loaded from: classes10.dex */
public class o2 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f222821d;

    public o2(b3 b3Var) {
        this.f222821d = b3Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        b3 b3Var = this.f222821d;
        ViewGroup.LayoutParams layoutParams = b3Var.f222695i.getLayoutParams();
        layoutParams.height = (int) fFloatValue;
        b3Var.f222695i.setLayoutParams(layoutParams);
    }
}
