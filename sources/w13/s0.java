package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class s0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388390d;

    public s0(ShuffleView shuffleView) {
        this.f388390d = shuffleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i16 = 0;
        ShuffleView shuffleView = this.f388390d;
        if (fFloatValue == 0.0f) {
            shuffleView.f136467y.clear();
            shuffleView.f136468z.clear();
            while (i16 < shuffleView.f136464v) {
                shuffleView.f136467y.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationX()));
                shuffleView.f136468z.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationY()));
                i16++;
            }
            return;
        }
        while (i16 < shuffleView.f136464v) {
            View view = (View) ((ArrayList) shuffleView.f136449d).get(i16);
            if (i16 < shuffleView.f136467y.size()) {
                v0 v0Var = shuffleView.f136450e;
                int i17 = v0Var.f388394a;
                if (i17 == 1) {
                    v0Var.getClass();
                    float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    shuffleView.f136450e.getClass();
                    view.setScaleX((1.0f - ((i16 + 1) * 0.01f)) + (fFloatValue2 * 0.01f));
                    view.setTranslationY((shuffleView.h(i16) * fFloatValue) + ((1.0f - fFloatValue) * ((Float) shuffleView.f136468z.get(i16)).floatValue()));
                } else if (i17 == 2) {
                    view.setScaleY((1.0f - (v0Var.f388397d * (i16 + 1))) + (((Float) valueAnimator.getAnimatedValue()).floatValue() * shuffleView.f136450e.f388397d));
                    view.setTranslationX((shuffleView.g(i16) * fFloatValue) + ((1.0f - fFloatValue) * ((Float) shuffleView.f136467y.get(i16)).floatValue()));
                }
            }
            i16++;
        }
    }
}
