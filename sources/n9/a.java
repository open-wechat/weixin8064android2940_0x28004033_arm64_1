package n9;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;

/* loaded from: classes12.dex */
public class a extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ HideBottomViewOnScrollBehavior f309426d;

    public a(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior) {
        this.f309426d = hideBottomViewOnScrollBehavior;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f309426d.f25983f = null;
    }
}
