package s9;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;

/* loaded from: classes12.dex */
public abstract class b {
    /* JADX WARN: Multi-variable type inference failed */
    public static Animator a(j jVar, float f16, float f17, float f18) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(jVar, (Property<j, V>) g.f354038a, f.f354036b, new i(f16, f17, f18));
        i revealInfo = jVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) jVar, (int) f16, (int) f17, revealInfo.f354042c, f18);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }
}
