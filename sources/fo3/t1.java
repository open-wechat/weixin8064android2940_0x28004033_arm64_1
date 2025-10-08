package fo3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;

/* loaded from: classes13.dex */
public final class t1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ boolean f232477d;

    /* renamed from: e */
    public final /* synthetic */ ScanSharedMaskView f232478e;

    /* renamed from: f */
    public final /* synthetic */ AnimatorListenerAdapter f232479f;

    public t1(boolean z16, ScanSharedMaskView scanSharedMaskView, AnimatorListenerAdapter animatorListenerAdapter) {
        this.f232477d = z16;
        this.f232478e = scanSharedMaskView;
        this.f232479f = animatorListenerAdapter;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f232479f;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationCancel(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        if (!this.f232477d) {
            int i16 = ScanSharedMaskView.F;
            ScanSharedMaskView scanSharedMaskView = this.f232478e;
            scanSharedMaskView.f();
            ImageView imageView = scanSharedMaskView.f150421m;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("blurMaskView");
                throw null;
            }
            imageView.setVisibility(8);
        }
        AnimatorListenerAdapter animatorListenerAdapter = this.f232479f;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationEnd(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationPause(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f232479f;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationPause(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f232479f;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationRepeat(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public void onAnimationResume(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f232479f;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationResume(animation);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        AnimatorListenerAdapter animatorListenerAdapter = this.f232479f;
        if (animatorListenerAdapter != null) {
            animatorListenerAdapter.onAnimationStart(animation);
        }
    }
}
