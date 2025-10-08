package fo3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class v0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScanInfoMaskView f232488d;

    /* renamed from: e */
    public final /* synthetic */ boolean f232489e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.e0 f232490f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.e0 f232491g;

    public v0(ScanInfoMaskView scanInfoMaskView, boolean z16, kotlin.jvm.internal.e0 e0Var, kotlin.jvm.internal.e0 e0Var2) {
        this.f232488d = scanInfoMaskView;
        this.f232489e = z16;
        this.f232490f = e0Var;
        this.f232491g = e0Var2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanInfoMaskView scanInfoMaskView = this.f232488d;
        View view = scanInfoMaskView.f150370f;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showLoadingViewInternal$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showLoadingViewInternal$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view2 = scanInfoMaskView.f150369e;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showLoadingViewInternal$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showLoadingViewInternal$4", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f232489e) {
            scanInfoMaskView.f150378q = true;
            float f16 = this.f232490f.f292774d;
            float f17 = 0;
            float f18 = f16 + ((f17 - f16) * fFloatValue);
            float f19 = this.f232491g.f292774d;
            float f26 = f19 + ((f17 - f19) * fFloatValue);
            View view3 = scanInfoMaskView.f150371g;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("loadingIcon");
                throw null;
            }
            view3.setTranslationX(f18);
            View view4 = scanInfoMaskView.f150371g;
            if (view4 != null) {
                view4.setTranslationY(f26);
            } else {
                kotlin.jvm.internal.o.o("loadingIcon");
                throw null;
            }
        }
    }
}
