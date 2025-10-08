package w13;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.luckymoney.f2f.ui.ShuffleView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class p0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f388381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f388382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ShuffleView f388383f;

    public p0(ShuffleView shuffleView, int i16, int i17) {
        this.f388383f = shuffleView;
        this.f388381d = i16;
        this.f388382e = i17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i16;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i17 = 0;
        ShuffleView shuffleView = this.f388383f;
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
        int i18 = this.f388381d;
        if (i18 > 0) {
            while (true) {
                i16 = shuffleView.f136463u;
                if (i17 >= i16 - 1) {
                    break;
                }
                float f16 = 1.0f - fFloatValue;
                int i19 = i17 + 1;
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationX((((Float) shuffleView.f136467y.get(i17)).floatValue() * f16) + ((shuffleView.g(i17) - (i19 * shuffleView.getTouchScaleTranslationX())) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationY((((Float) shuffleView.f136468z.get(i17)).floatValue() * f16) + (shuffleView.h(i17) * fFloatValue));
                i17 = i19;
            }
            ((View) ((ArrayList) shuffleView.f136449d).get(i16 - 1)).setTranslationX((((Float) shuffleView.f136467y.get(shuffleView.f136463u - 1)).floatValue() * (1.0f - fFloatValue)) + ((shuffleView.g(shuffleView.f136463u - 1) - ((shuffleView.getTouchScaleTranslationX() * i18) / 2.0f)) * fFloatValue));
        } else {
            while (i17 < shuffleView.f136463u) {
                float f17 = 1.0f - fFloatValue;
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationX((((Float) shuffleView.f136467y.get(i17)).floatValue() * f17) + (shuffleView.g(i17) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i17)).setTranslationY((((Float) shuffleView.f136468z.get(i17)).floatValue() * f17) + (shuffleView.h(i17) * fFloatValue));
                i17++;
            }
        }
        int i26 = this.f388382e;
        if (i26 <= 0) {
            for (int i27 = shuffleView.f136463u; i27 < shuffleView.f136464v; i27++) {
                float f18 = 1.0f - fFloatValue;
                ((View) ((ArrayList) shuffleView.f136449d).get(i27)).setTranslationX((((Float) shuffleView.f136467y.get(i27)).floatValue() * f18) + (shuffleView.g(i27) * fFloatValue));
                ((View) ((ArrayList) shuffleView.f136449d).get(i27)).setTranslationY((((Float) shuffleView.f136468z.get(i27)).floatValue() * f18) + (shuffleView.h(i27) * fFloatValue));
            }
            return;
        }
        float f19 = 1.0f - fFloatValue;
        shuffleView.f136462t.setTranslationX((((Float) shuffleView.f136467y.get(shuffleView.f136463u)).floatValue() * f19) + ((shuffleView.g(shuffleView.f136463u) + ((shuffleView.getTouchScaleTranslationX() * i26) / 2.0f)) * fFloatValue));
        shuffleView.f136462t.setTranslationY((((Float) shuffleView.f136468z.get(shuffleView.f136463u)).floatValue() * f19) + (shuffleView.h(shuffleView.f136463u) * fFloatValue));
        int i28 = shuffleView.f136463u;
        while (true) {
            i28++;
            if (i28 >= shuffleView.f136464v) {
                return;
            }
            ((View) ((ArrayList) shuffleView.f136449d).get(i28)).setTranslationX((((Float) shuffleView.f136467y.get(i28)).floatValue() * f19) + ((shuffleView.g(i28) + ((shuffleView.f136464v - i28) * shuffleView.getTouchScaleTranslationX())) * fFloatValue));
            ((View) ((ArrayList) shuffleView.f136449d).get(i28)).setTranslationY((((Float) shuffleView.f136468z.get(i28)).floatValue() * f19) + (shuffleView.h(i28) * fFloatValue));
        }
    }
}
