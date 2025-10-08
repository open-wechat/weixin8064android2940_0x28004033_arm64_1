package qn2;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f338196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f338198f;

    public i(View view, int i16, TextView textView) {
        this.f338196d = view;
        this.f338197e = i16;
        this.f338198f = textView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        View view = this.f338196d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/animation/btncarousel/ToolbarButtonCarouselAnimationHelper$getSingleButtonEduAnimator$disappearAnimator$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/animation/btncarousel/ToolbarButtonCarouselAnimationHelper$getSingleButtonEduAnimator$disappearAnimator$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        float f16 = 1.0f - fFloatValue;
        int i16 = this.f338197e;
        this.f338196d.setTranslationY((-i16) * f16);
        TextView textView = this.f338198f;
        textView.setAlpha(f16);
        textView.setTranslationY(f16 * (-i16));
    }
}
