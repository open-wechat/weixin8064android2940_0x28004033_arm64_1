package n5;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class p1 {
    public static Animator a(View view, m1 m1Var, int i16, int i17, float f16, float f17, float f18, float f19, TimeInterpolator timeInterpolator) {
        float f26;
        float f27;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) m1Var.f308818b.getTag(R.id.oj7)) != null) {
            f26 = (r4[0] - i16) + translationX;
            f27 = (r4[1] - i17) + translationY;
        } else {
            f26 = f16;
            f27 = f17;
        }
        int iRound = i16 + Math.round(f26 - translationX);
        int iRound2 = i17 + Math.round(f27 - translationY);
        view.setTranslationX(f26);
        view.setTranslationY(f27);
        if (f26 == f18 && f27 == f19) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f26, f18), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f27, f19));
        o1 o1Var = new o1(view, m1Var.f308818b, iRound, iRound2, translationX, translationY);
        objectAnimatorOfPropertyValuesHolder.addListener(o1Var);
        objectAnimatorOfPropertyValuesHolder.addPauseListener(o1Var);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }
}
