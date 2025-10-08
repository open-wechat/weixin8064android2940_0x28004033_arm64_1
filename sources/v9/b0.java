package v9;

import android.animation.ValueAnimator;
import android.widget.TextView;

/* loaded from: classes3.dex */
public class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f380262d;

    public b0(c0 c0Var, TextView textView) {
        this.f380262d = textView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        TextView textView = this.f380262d;
        textView.setScaleX(fFloatValue);
        textView.setScaleY(fFloatValue);
    }
}
