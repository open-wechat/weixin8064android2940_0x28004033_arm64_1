package j45;

import android.animation.Animator;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes8.dex */
public final class g0 extends i0 {
    @Override // j45.i0, android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        VASActivity.Companion.getClass();
        VASActivity.vasController.f();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        VASActivity.Companion.getClass();
        VASActivity.vasController.b();
    }
}
