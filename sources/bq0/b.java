package bq0;

import android.animation.ValueAnimator;
import android.view.View;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f17366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f17367e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f17368f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f17369g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f17370h;

    public b(View view, Integer num, View view2, m9.c cVar, int i16, p pVar, float f16) {
        this.f17366d = view;
        this.f17367e = num;
        this.f17368f = view2;
        this.f17369g = pVar;
        this.f17370h = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (fFloatValue > 0.95d) {
            View view = this.f17366d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/anim/ComposingAddTitlePanelAnimation$startCloseAnimation$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/text/anim/ComposingAddTitlePanelAnimation$startCloseAnimation$2", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        Integer num = this.f17367e;
        if (num != null) {
            Integer numEvaluate = m9.c.f303593a.evaluate(fFloatValue, num, 0);
            o.f(numEvaluate, "evaluate(...)");
            this.f17368f.setBackgroundColor(numEvaluate.intValue());
        }
        float f16 = 1 - fFloatValue;
        this.f17369g.invoke(Float.valueOf(this.f17370h * f16), Float.valueOf(f16));
    }
}
