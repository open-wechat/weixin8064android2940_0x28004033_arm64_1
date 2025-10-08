package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388385d;

    public q0(ShuffleView shuffleView) {
        this.f388385d = shuffleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ShuffleView shuffleView = this.f388385d;
        if (fFloatValue == 0.0f) {
            shuffleView.f136467y.clear();
            shuffleView.f136468z.clear();
            for (int i16 = 0; i16 < shuffleView.f136464v; i16++) {
                shuffleView.f136467y.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationX()));
                shuffleView.f136468z.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationY()));
            }
            return;
        }
        float f16 = 1.0f - fFloatValue;
        ((View) ((ArrayList) shuffleView.f136449d).get(0)).setTranslationX((((Float) shuffleView.f136467y.get(0)).floatValue() * f16) + (shuffleView.g(0) * fFloatValue));
        ((View) ((ArrayList) shuffleView.f136449d).get(0)).setTranslationY((((Float) shuffleView.f136468z.get(0)).floatValue() * f16) + (shuffleView.h(0) * fFloatValue));
        for (int i17 = 1; i17 < shuffleView.f136464v; i17++) {
            ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationX((((Float) shuffleView.f136467y.get(i17)).floatValue() * f16) + (shuffleView.g(i17) * fFloatValue));
            ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationY((((Float) shuffleView.f136468z.get(i17)).floatValue() * f16) + (shuffleView.h(i17) * fFloatValue));
        }
    }
}
