package r05;

import android.animation.Animator;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class h implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ j f341343d;

    /* renamed from: e */
    public final /* synthetic */ float f341344e;

    public h(j jVar, float f16) {
        this.f341343d = jVar;
        this.f341344e = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f341343d.f341359g = this.f341344e;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
