package y62;

import android.animation.Animator;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class be implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ge f430297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f430299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f430300g;

    public be(ge geVar, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f430297d = geVar;
        this.f430298e = h0Var;
        this.f430299f = c0Var;
        this.f430300g = continuation;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ge geVar = this.f430297d;
        com.tencent.mm.sdk.platformtools.m2.j(geVar.f430726m, "dismissAnim end", null);
        FrameLayout frameLayout = geVar.f430727n;
        kotlin.jvm.internal.h0 h0Var = this.f430298e;
        if (frameLayout != null) {
            frameLayout.removeView((View) h0Var.f292782d);
        }
        if (this.f430299f.f292771d) {
            geVar.f430731r.offer(h0Var.f292782d);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f430300g.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
