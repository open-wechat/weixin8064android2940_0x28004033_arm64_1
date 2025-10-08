package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class o0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388379d;

    public o0(ShuffleView shuffleView) {
        this.f388379d = shuffleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i16 = 0;
        ShuffleView shuffleView = this.f388379d;
        if (fFloatValue != 0.0f) {
            while (i16 < shuffleView.f136464v) {
                float f16 = 1.0f - fFloatValue;
                ((View) ((ArrayList) shuffleView.f136449d).get(i16)).setTranslationX((((Float) shuffleView.f136467y.get(i16)).floatValue() * f16) + (shuffleView.g(i16) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i16)).setTranslationY((((Float) shuffleView.f136468z.get(i16)).floatValue() * f16) + (shuffleView.h(i16) * fFloatValue));
                i16++;
            }
            return;
        }
        shuffleView.f136467y.clear();
        shuffleView.f136468z.clear();
        while (i16 < shuffleView.f136464v) {
            shuffleView.f136467y.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationX()));
            shuffleView.f136468z.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationY()));
            i16++;
        }
    }
}
