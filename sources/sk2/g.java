package sk2;

import android.animation.Animator;

/* loaded from: classes2.dex */
public final class g extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f356972d;

    public g(j jVar) {
        this.f356972d = jVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f356972d.J3();
    }
}
