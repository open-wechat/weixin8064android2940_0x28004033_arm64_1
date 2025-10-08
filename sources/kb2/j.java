package kb2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes3.dex */
public final class j extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ s f288113d;

    public j(s sVar) {
        this.f288113d = sVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f288113d.f3734d.setVisibility(4);
    }
}
