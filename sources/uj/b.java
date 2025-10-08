package uj;

import android.animation.Animator;

/* loaded from: classes13.dex */
public class b implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ c f373342d;

    public b(c cVar) {
        this.f373342d = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        c cVar = this.f373342d;
        cVar.f373358a = true;
        cVar.f373359b = false;
        cVar.f373351k = 0L;
        cVar.f373344d.N();
        cVar.f373344d.r();
        Animator.AnimatorListener animatorListener = cVar.f373352l;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animator);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        c cVar = this.f373342d;
        cVar.f373344d.N = true;
        cVar.f373358a = false;
        cVar.f373359b = true;
    }
}
