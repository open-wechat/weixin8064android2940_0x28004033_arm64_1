package s65;

import android.animation.Animator;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class v3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f352654e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f352655f;

    public v3(RefreshLoadMoreLayout refreshLoadMoreLayout, kotlin.jvm.internal.e0 e0Var, di5.a aVar) {
        this.f352653d = refreshLoadMoreLayout;
        this.f352654e = e0Var;
        this.f352655f = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352653d;
        refreshLoadMoreLayout.C = false;
        refreshLoadMoreLayout.setTranslationY(this.f352654e.f292774d);
        this.f352655f.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f352653d.C = true;
    }
}
