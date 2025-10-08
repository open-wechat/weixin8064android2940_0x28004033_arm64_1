package fo3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;

/* loaded from: classes13.dex */
public final class u1 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanSharedMaskView f232484d;

    /* renamed from: e */
    public final /* synthetic */ boolean f232485e;

    public u1(ScanSharedMaskView scanSharedMaskView, boolean z16) {
        this.f232484d = scanSharedMaskView;
        this.f232485e = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationCancel(animation);
        int i16 = ScanSharedMaskView.F;
        this.f232484d.h(this.f232485e);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        int i16 = ScanSharedMaskView.F;
        this.f232484d.h(this.f232485e);
    }
}
