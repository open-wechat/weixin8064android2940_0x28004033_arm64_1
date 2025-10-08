package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class n0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ShuffleView f388377d;

    public n0(ShuffleView shuffleView) {
        this.f388377d = shuffleView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ShuffleView shuffleView = this.f388377d;
        if (fFloatValue == 0.0f) {
            shuffleView.f136467y.clear();
            shuffleView.f136468z.clear();
            for (int i16 = 0; i16 < shuffleView.f136464v; i16++) {
                shuffleView.f136467y.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationX()));
                shuffleView.f136468z.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i16)).getTranslationY()));
            }
            return;
        }
        View view = shuffleView.f136460r;
        if (view != null) {
            view.setTranslationY((((Float) shuffleView.f136468z.get(0)).floatValue() * (1.0f - fFloatValue)) - ((shuffleView.f136460r.getHeight() * fFloatValue) / 7.0f));
        }
        for (int i17 = 1; i17 < shuffleView.f136464v; i17++) {
            List list = shuffleView.f136449d;
            if (list != null && ((ArrayList) list).get(i17) != null) {
                float f16 = 1.0f - fFloatValue;
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationX((((Float) shuffleView.f136467y.get(i17)).floatValue() * f16) + (shuffleView.g(i17) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationY((((Float) shuffleView.f136468z.get(i17)).floatValue() * f16) + (shuffleView.h(i17) * fFloatValue));
            }
        }
    }
}
