package fo3;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ScanInfoMaskView f232466d;

    /* renamed from: e */
    public final /* synthetic */ float f232467e;

    /* renamed from: f */
    public final /* synthetic */ float f232468f;

    public s0(ScanInfoMaskView scanInfoMaskView, float f16, float f17) {
        this.f232466d = scanInfoMaskView;
        this.f232467e = f16;
        this.f232468f = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ScanInfoMaskView scanInfoMaskView = this.f232466d;
        View view = scanInfoMaskView.f150372h;
        if (view == null) {
            kotlin.jvm.internal.o.o("infoLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showInfoViewWithAnimation$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView$showInfoViewWithAnimation$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        TextView textView = scanInfoMaskView.f150374m;
        if (textView == null) {
            kotlin.jvm.internal.o.o("opButton");
            throw null;
        }
        textView.setAlpha(fFloatValue);
        float f16 = 0;
        float f17 = this.f232467e;
        float f18 = f17 + ((f16 - f17) * fFloatValue);
        float f19 = this.f232468f;
        float f26 = f19 + ((f16 - f19) * fFloatValue);
        ImageView imageView = scanInfoMaskView.f150373i;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("infoIcon");
            throw null;
        }
        imageView.setTranslationX(f18);
        ImageView imageView2 = scanInfoMaskView.f150373i;
        if (imageView2 != null) {
            imageView2.setTranslationY(f26);
        } else {
            kotlin.jvm.internal.o.o("infoIcon");
            throw null;
        }
    }
}
