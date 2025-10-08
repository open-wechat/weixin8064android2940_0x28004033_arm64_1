package qn2;

import android.animation.Animator;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class g implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f338187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f338188e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f338189f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f338190g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s0 f338191h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f338192i;

    public g(di5.a aVar, s0 s0Var, a aVar2, di5.a aVar3, s0 s0Var2, a aVar4) {
        this.f338187d = aVar;
        this.f338188e = s0Var;
        this.f338189f = aVar2;
        this.f338190g = aVar3;
        this.f338191h = s0Var2;
        this.f338192i = aVar4;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f338190g.invoke();
        m2.j("ToolbarButtonCarouselAnimationHelper", "getSingleButtonEduAnimator: single animation onCancel. holder=" + this.f338191h + ", data=" + this.f338192i, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f338187d.invoke();
        m2.j("ToolbarButtonCarouselAnimationHelper", "getSingleButtonEduAnimator: single animation onEnd. holder=" + this.f338188e + ", data=" + this.f338189f, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
