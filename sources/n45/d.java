package n45;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.lifecycle.m;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f308735d;

    public d(e eVar) {
        this.f308735d = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        o.g(animator, "animator");
        animator.removeListener(this);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        o.g(animator, "animator");
        this.f308735d.f308738f.f(m.ON_RESUME);
    }
}
