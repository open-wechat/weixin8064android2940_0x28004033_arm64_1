package m72;

import android.animation.Animator;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f303007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f303008e;

    public c(MMPAGView mMPAGView, float f16) {
        this.f303007d = mMPAGView;
        this.f303008e = f16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f303007d.setTranslationY(this.f303008e);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
