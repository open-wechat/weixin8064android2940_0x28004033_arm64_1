package j55;

import android.animation.Animator;
import com.tencent.mm.ui.widget.cropview.CropLayout;

/* loaded from: classes3.dex */
public final class z implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Animator.AnimatorListener f277408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CropLayout f277409e;

    public z(Animator.AnimatorListener animatorListener, CropLayout cropLayout) {
        this.f277408d = animatorListener;
        this.f277409e = cropLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Animator.AnimatorListener animatorListener = this.f277408d;
        if (animatorListener != null) {
            animatorListener.onAnimationCancel(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Animator.AnimatorListener animatorListener = this.f277408d;
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(animation);
        }
        h onChangeListener = this.f277409e.getOnChangeListener();
        i iVar = onChangeListener instanceof i ? (i) onChangeListener : null;
        if (iVar != null) {
            iVar.b();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Animator.AnimatorListener animatorListener = this.f277408d;
        if (animatorListener != null) {
            animatorListener.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Animator.AnimatorListener animatorListener = this.f277408d;
        if (animatorListener != null) {
            animatorListener.onAnimationStart(animation);
        }
    }
}
