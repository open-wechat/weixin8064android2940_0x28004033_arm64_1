package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ int f388354d;

    /* renamed from: e */
    public final /* synthetic */ ShuffleView f388355e;

    public f0(ShuffleView shuffleView, int i16) {
        this.f388355e = shuffleView;
        this.f388354d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i16 = this.f388354d;
        while (true) {
            ShuffleView shuffleView = this.f388355e;
            if (i16 >= shuffleView.f136464v - 1) {
                return;
            }
            View view = (View) ((ArrayList) shuffleView.f136449d).get(i16);
            v0 v0Var = shuffleView.f136450e;
            int i17 = v0Var.f388394a;
            if (i17 == 1) {
                v0Var.getClass();
                int i18 = i16 + 1;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                shuffleView.f136450e.getClass();
                view.setScaleX((1.0f - (i18 * 0.01f)) + (fFloatValue * 0.01f));
                int i19 = shuffleView.f136450e.f388395b;
                if (i19 == 2) {
                    view.setTranslationY(shuffleView.h(i18) - (((Float) valueAnimator.getAnimatedValue()).floatValue() * shuffleView.f136466x));
                } else if (i19 == 1) {
                    view.setTranslationY(shuffleView.h(i18) + (((Float) valueAnimator.getAnimatedValue()).floatValue() * shuffleView.f136466x));
                }
            } else if (i17 == 2) {
                float f16 = v0Var.f388397d;
                int i26 = i16 + 1;
                view.setScaleY((1.0f - (f16 * i26)) + (((Float) valueAnimator.getAnimatedValue()).floatValue() * shuffleView.f136450e.f388397d));
                int i27 = shuffleView.f136450e.f388395b;
                if (i27 == 3) {
                    view.setTranslationX(shuffleView.g(i26) + (((Float) valueAnimator.getAnimatedValue()).floatValue() * shuffleView.f136465w));
                } else if (i27 == 4) {
                    view.setTranslationX(shuffleView.g(i26) - (((Float) valueAnimator.getAnimatedValue()).floatValue() * shuffleView.f136465w));
                }
            }
            i16++;
        }
    }
}
