package h52;

import android.animation.Animator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class r implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ x f259149d;

    public r(x xVar, x xVar2) {
        this.f259149d = xVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ImageView imageView = this.f259149d.f259166j;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        } else {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        ImageView imageView = this.f259149d.f259166j;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        } else {
            kotlin.jvm.internal.o.o("scanLine");
            throw null;
        }
    }
}
