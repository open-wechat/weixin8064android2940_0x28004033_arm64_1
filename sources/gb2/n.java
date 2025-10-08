package gb2;

import android.animation.Animator;

/* loaded from: classes14.dex */
public final class n implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ o f237110d;

    /* renamed from: e */
    public final /* synthetic */ boolean f237111e;

    public n(o oVar, boolean z16) {
        this.f237110d = oVar;
        this.f237111e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        o oVar = this.f237110d;
        oVar.getPkExtraView().setVisibility(8);
        if (this.f237111e) {
            oVar.getFinderLiveMicAnchorAudioLayout().setVisibility(0);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        o oVar = this.f237110d;
        oVar.getPkExtraView().setVisibility(8);
        if (this.f237111e) {
            oVar.getFinderLiveMicAnchorAudioLayout().setVisibility(0);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }
}
