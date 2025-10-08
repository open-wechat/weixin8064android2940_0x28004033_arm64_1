package g4;

import android.animation.ValueAnimator;
import android.view.ViewPropertyAnimator;

/* loaded from: classes12.dex */
public abstract class d2 {
    public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
    }
}
