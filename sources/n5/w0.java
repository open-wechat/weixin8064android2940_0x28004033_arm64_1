package n5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.transition.Transition;

/* loaded from: classes11.dex */
public class w0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0.b f308873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Transition f308874e;

    public w0(Transition transition, t0.b bVar) {
        this.f308874e = transition;
        this.f308873d = bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f308873d.remove(animator);
        this.f308874e.f8081y.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f308874e.f8081y.add(animator);
    }
}
