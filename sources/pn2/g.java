package pn2;

import android.animation.Animator;
import android.view.View;

/* loaded from: classes2.dex */
public final class g extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f329016d;

    public g(View view) {
        this.f329016d = view;
    }

    @Override // z22.z, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f329016d;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f329016d;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }
}
