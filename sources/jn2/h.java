package jn2;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f281427d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f281428e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f281429f;

    public h(View view, float f16, float f17) {
        this.f281427d = view;
        this.f281428e = f16;
        this.f281429f = f17;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        View view = this.f281427d;
        float f16 = this.f281429f;
        float f17 = this.f281428e;
        float f18 = f17 + ((f16 - f17) * animatedFraction);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f18));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper$showSpeedPlayAnim$createAnimator$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/speed/FinderSpeedTipsAnimateHelper$showSpeedPlayAnim$createAnimator$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
