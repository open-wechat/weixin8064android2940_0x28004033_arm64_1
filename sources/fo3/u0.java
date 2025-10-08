package fo3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ScanInfoMaskView f232481d;

    /* renamed from: e */
    public final /* synthetic */ boolean f232482e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f232483f;

    public u0(ScanInfoMaskView scanInfoMaskView, boolean z16, di5.a aVar) {
        this.f232481d = scanInfoMaskView;
        this.f232482e = z16;
        this.f232483f = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationCancel(animation);
        this.f232481d.f150378q = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        kotlin.jvm.internal.o.g(animation, "animation");
        ScanInfoMaskView scanInfoMaskView = this.f232481d;
        View view = scanInfoMaskView.f150369e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showLoadingViewInternal$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showLoadingViewInternal$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = scanInfoMaskView.f150369e;
        if (view2 != null && (viewPropertyAnimatorAnimate = view2.animate()) != null) {
            viewPropertyAnimatorAnimate.setListener(null);
        }
        scanInfoMaskView.f150378q = false;
        if (this.f232482e) {
            this.f232483f.invoke();
        }
    }
}
