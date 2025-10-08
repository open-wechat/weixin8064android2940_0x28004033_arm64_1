package uj;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class k implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f373371d;

    public k(l lVar) {
        this.f373371d = lVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        l lVar = this.f373371d;
        lVar.f373358a = true;
        lVar.f373377h = 0.0f;
        lVar.f373378i = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        l lVar = this.f373371d;
        lVar.f373358a = true;
        lVar.f373377h = 0.0f;
        lVar.f373378i = 0.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        l lVar = this.f373371d;
        lVar.f373358a = false;
        lVar.f373377h = 0.0f;
        lVar.f373378i = 0.0f;
    }
}
