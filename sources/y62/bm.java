package y62;

import android.animation.Animator;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class bm implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm f430316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f430317e;

    public bm(dm dmVar, ImageView imageView) {
        this.f430316d = dmVar;
        this.f430317e = imageView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ImageView imageView = this.f430317e;
        imageView.setVisibility(8);
        md2.k4.f304092a.Q2(imageView);
        dm dmVar = this.f430316d;
        kotlinx.coroutines.q2 q2Var = dmVar.f430474p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        dmVar.f430474p = ld2.u.p(dmVar, null, null, new zl(dmVar, null), 3, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        dm dmVar = this.f430316d;
        FrameLayout frameLayoutN3 = dmVar.N3();
        if (frameLayoutN3 != null) {
            frameLayoutN3.setVisibility(0);
        }
        this.f430317e.setVisibility(0);
        kotlinx.coroutines.q2 q2Var = dmVar.f430474p;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
