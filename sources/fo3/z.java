package fo3;

import android.animation.Animator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;

/* loaded from: classes13.dex */
public final class z implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ di5.a f232504d;

    /* renamed from: e */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232505e;

    public z(di5.a aVar, ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232504d = aVar;
        this.f232505e = scanCodeProductMergeMaskView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f232504d.invoke();
        this.f232505e.D1 = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }
}
