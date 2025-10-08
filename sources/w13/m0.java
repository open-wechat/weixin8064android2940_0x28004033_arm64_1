package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class m0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f388373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f388374e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShuffleView f388375f;

    public m0(ShuffleView shuffleView, int i16, int i17) {
        this.f388375f = shuffleView;
        this.f388373d = i16;
        this.f388374e = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i16;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i17 = 0;
        ShuffleView shuffleView = this.f388375f;
        if (fFloatValue == 0.0f) {
            shuffleView.f136467y.clear();
            shuffleView.f136468z.clear();
            while (i17 < shuffleView.f136464v) {
                shuffleView.f136467y.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i17)).getTranslationX()));
                shuffleView.f136468z.add(Float.valueOf(((View) ((ArrayList) shuffleView.f136449d).get(i17)).getTranslationY()));
                i17++;
            }
            return;
        }
        int i18 = this.f388373d;
        if (i18 > 0) {
            while (true) {
                i16 = shuffleView.f136461s;
                if (i17 >= i16 - 1) {
                    break;
                }
                float f16 = 1.0f - fFloatValue;
                int i19 = i17 + 1;
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationX((((Float) shuffleView.f136467y.get(i17)).floatValue() * f16) + ((shuffleView.g(i17) - (i19 * shuffleView.getSelectScaleTranslationX())) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationY((((Float) shuffleView.f136468z.get(i17)).floatValue() * f16) + (shuffleView.h(i17) * fFloatValue));
                i17 = i19;
            }
            float f17 = 1.0f - fFloatValue;
            ((View) ((ArrayList) shuffleView.f136449d).get(i16 - 1)).setTranslationX((((Float) shuffleView.f136467y.get(shuffleView.f136461s - 1)).floatValue() * f17) + ((shuffleView.g(shuffleView.f136461s - 1) - ((shuffleView.getSelectScaleTranslationX() * i18) / 2.0f)) * fFloatValue));
            ((View) ((ArrayList) shuffleView.f136449d).get(shuffleView.f136461s - 1)).setTranslationY((((Float) shuffleView.f136468z.get(shuffleView.f136461s - 1)).floatValue() * f17) + (shuffleView.h(shuffleView.f136461s - 1) * fFloatValue));
        } else {
            while (i17 < shuffleView.f136461s) {
                float f18 = 1.0f - fFloatValue;
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationX((((Float) shuffleView.f136467y.get(i17)).floatValue() * f18) + (shuffleView.g(i17) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationY((((Float) shuffleView.f136468z.get(i17)).floatValue() * f18) + (shuffleView.h(i17) * fFloatValue));
                i17++;
            }
        }
        int i26 = this.f388374e;
        if (i26 > 0) {
            float f19 = 1.0f - fFloatValue;
            shuffleView.f136460r.setTranslationX((((Float) shuffleView.f136467y.get(shuffleView.f136461s)).floatValue() * f19) + ((shuffleView.g(shuffleView.f136461s) + ((shuffleView.getSelectScaleTranslationX() * i26) / 2.0f)) * fFloatValue));
            int i27 = shuffleView.f136461s;
            while (true) {
                i27++;
                if (i27 >= shuffleView.f136464v) {
                    break;
                }
                ((View) ((ArrayList) shuffleView.f136449d).get(i27)).setTranslationX((((Float) shuffleView.f136467y.get(i27)).floatValue() * f19) + ((shuffleView.g(i27) + ((shuffleView.f136464v - i27) * shuffleView.getSelectScaleTranslationX())) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i27)).setTranslationY((((Float) shuffleView.f136468z.get(i27)).floatValue() * f19) + (shuffleView.h(i27) * fFloatValue));
            }
        } else {
            for (int i28 = shuffleView.f136461s; i28 < shuffleView.f136464v; i28++) {
                float f26 = 1.0f - fFloatValue;
                ((View) ((ArrayList) shuffleView.f136449d).get(i28)).setTranslationX((((Float) shuffleView.f136467y.get(i28)).floatValue() * f26) + (shuffleView.g(i28) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i28)).setTranslationY((((Float) shuffleView.f136468z.get(i28)).floatValue() * f26) + (shuffleView.h(i28) * fFloatValue));
            }
        }
        shuffleView.f136460r.setTranslationY(((1.0f - fFloatValue) * ((Float) shuffleView.f136468z.get(shuffleView.f136461s)).floatValue()) - ((fFloatValue * shuffleView.f136460r.getHeight()) / 7.0f));
    }
}
