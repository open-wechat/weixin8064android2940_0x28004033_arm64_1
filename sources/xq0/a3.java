package xq0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;

/* loaded from: classes3.dex */
public final class a3 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnimatorListenerAdapter f426208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f426209e;

    public a3(AnimatorListenerAdapter animatorListenerAdapter, ViewPropertyAnimator viewPropertyAnimator) {
        this.f426208d = animatorListenerAdapter;
        this.f426209e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordButton", "playReverseAni no record >> end", null);
        this.f426208d.onAnimationEnd(animation);
        this.f426209e.setListener(null);
    }
}
