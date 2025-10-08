package l5;

import android.animation.Animator;

/* loaded from: classes12.dex */
public class c implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ d f295774d;

    /* renamed from: e */
    public final /* synthetic */ e f295775e;

    public c(e eVar, d dVar) {
        this.f295775e = eVar;
        this.f295774d = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        e eVar = this.f295775e;
        d dVar = this.f295774d;
        eVar.a(1.0f, dVar, true);
        dVar.f295786k = dVar.f295780e;
        dVar.f295787l = dVar.f295781f;
        dVar.f295788m = dVar.f295782g;
        dVar.a((dVar.f295785j + 1) % dVar.f295784i.length);
        if (!eVar.f295805i) {
            eVar.f295804h += 1.0f;
            return;
        }
        eVar.f295805i = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (dVar.f295789n) {
            dVar.f295789n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f295775e.f295804h = 0.0f;
    }
}
