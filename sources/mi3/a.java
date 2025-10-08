package mi3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes13.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f305513d;

    public a(l lVar) {
        this.f305513d = lVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        l lVar = this.f305513d;
        lVar.f305533g.setVisibility(8);
        lVar.f305533g.setAlpha(1.0f);
    }
}
