package uj;

import android.animation.Animator;

/* loaded from: classes13.dex */
public final class h implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f373361d;

    public h(i iVar) {
        this.f373361d = iVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        i iVar = this.f373361d;
        iVar.f373358a = true;
        iVar.f373359b = false;
        iVar.f373366g = 0.0f;
        iVar.f373367h = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        i iVar = this.f373361d;
        iVar.f373358a = true;
        iVar.f373359b = false;
        iVar.f373366g = 0.0f;
        iVar.f373367h = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        i iVar = this.f373361d;
        iVar.f373358a = false;
        iVar.f373366g = 0.0f;
        iVar.f373367h = 0.0f;
    }
}
