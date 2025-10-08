package s65;

import android.animation.Animator;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class x3 implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f352670e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f352671f;

    public x3(RefreshLoadMoreLayout refreshLoadMoreLayout, float f16, di5.a aVar) {
        this.f352669d = refreshLoadMoreLayout;
        this.f352670e = f16;
        this.f352671f = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352669d;
        refreshLoadMoreLayout.C = false;
        refreshLoadMoreLayout.setTranslationY(this.f352670e);
        refreshLoadMoreLayout.Q = false;
        this.f352671f.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f352669d.C = true;
    }
}
