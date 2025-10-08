package qn2;

import android.animation.Animator;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class l implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ int f338205d;

    /* renamed from: e */
    public final /* synthetic */ s0 f338206e;

    /* renamed from: f */
    public final /* synthetic */ int f338207f;

    /* renamed from: g */
    public final /* synthetic */ s0 f338208g;

    public l(int i16, s0 s0Var, int i17, s0 s0Var2) {
        this.f338205d = i16;
        this.f338206e = s0Var;
        this.f338207f = i17;
        this.f338208g = s0Var2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        m.f338211g.remove(Integer.valueOf(this.f338207f));
        m2.j("ToolbarButtonCarouselAnimationHelper", "startButtonEduAnimation: animation onCancel. holder=" + this.f338208g, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m.f338211g.remove(Integer.valueOf(this.f338205d));
        m2.j("ToolbarButtonCarouselAnimationHelper", "startButtonEduAnimation: animation onEnd. holder=" + this.f338206e, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
