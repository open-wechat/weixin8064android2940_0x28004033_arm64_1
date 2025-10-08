package y45;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class r3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TouchMediaPreviewLayout f429919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f429920e;

    public r3(TouchMediaPreviewLayout touchMediaPreviewLayout, float f16) {
        this.f429919d = touchMediaPreviewLayout;
        this.f429920e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue("percent");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View backgroundView = this.f429919d.getBackgroundView();
        float fMin = Math.min(this.f429920e, 1.0f - fFloatValue);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMin));
        Collections.reverse(arrayList);
        ie0.a.d(backgroundView, arrayList.toArray(), "com/tencent/mm/ui/widget/TouchMediaPreviewLayout$removeTouchView$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        backgroundView.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(backgroundView, "com/tencent/mm/ui/widget/TouchMediaPreviewLayout$removeTouchView$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
