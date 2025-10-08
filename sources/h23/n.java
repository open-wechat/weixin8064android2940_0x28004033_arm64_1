package h23;

import android.animation.Animator;

/* loaded from: classes10.dex */
public final class n implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f258503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f258504e;

    public n(s sVar, k kVar) {
        this.f258503d = sVar;
        this.f258504e = kVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        s sVar = this.f258503d;
        boolean z16 = sVar.f258521h;
        k kVar = this.f258504e;
        if (z16) {
            sVar.b(kVar);
        } else {
            if (!sVar.f258527n) {
                kVar.f258494g = 2;
                return;
            }
            sVar.f258529p = false;
            kVar.f258494g = 3;
            s.a(sVar, kVar);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
