package cb1;

import android.animation.ObjectAnimator;
import android.view.View;

/* loaded from: classes8.dex */
public abstract class c3 {
    public static final ObjectAnimator a(View view, long j16) {
        kotlin.jvm.internal.o.g(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(j16);
        return objectAnimatorOfFloat;
    }

    public static ObjectAnimator b(View view, long j16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = 150;
        }
        kotlin.jvm.internal.o.g(view, "<this>");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(j16);
        return objectAnimatorOfFloat;
    }
}
