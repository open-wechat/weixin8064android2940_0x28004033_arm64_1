package b52;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f12645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rect f12646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Rect f12647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f12648g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12649h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f12650i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f12651m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f12652n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f12653o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ h0 f12654p;

    public g(View view, Rect rect, Rect rect2, int i16, int i17, int i18, int i19, int i26, int i27, h0 h0Var) {
        this.f12645d = view;
        this.f12646e = rect;
        this.f12647f = rect2;
        this.f12648g = i16;
        this.f12649h = i17;
        this.f12650i = i18;
        this.f12651m = i19;
        this.f12652n = i26;
        this.f12653o = i27;
        this.f12654p = h0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f16 != null) {
            float fFloatValue = f16.floatValue();
            View view = this.f12645d;
            Rect rect = this.f12646e;
            view.getGlobalVisibleRect(rect);
            rect.left = (int) (rect.left - view.getTranslationX());
            rect.right = (int) (rect.right - view.getTranslationX());
            rect.top = (int) (rect.top - view.getTranslationY());
            rect.bottom = (int) (rect.bottom - view.getTranslationY());
            int i16 = rect.left;
            Rect rect2 = this.f12647f;
            int i17 = i16 - rect2.left;
            int i18 = rect.bottom - rect2.bottom;
            float f17 = (this.f12648g * fFloatValue) - i17;
            view.setTranslationX(f17);
            view.setTranslationY((this.f12649h * fFloatValue) - i18);
            float f18 = this.f12650i + ((this.f12651m - r1) * fFloatValue);
            float f19 = this.f12652n + ((this.f12653o - r1) * fFloatValue);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) f18;
            layoutParams.height = (int) f19;
            view.setLayoutParams(layoutParams);
            Float f26 = (Float) this.f12654p.f292782d;
            if (f26 != null) {
                View view2 = this.f12645d;
                float fFloatValue2 = f26.floatValue();
                if (fFloatValue2 > 0.0f) {
                    float f27 = fFloatValue2 * (1.0f - fFloatValue);
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Float.valueOf(f27));
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver$transformView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver$transformView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    return;
                }
                float fAbs = Math.abs(fFloatValue2) * fFloatValue;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(fAbs));
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver$transformView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/jumper/observer/FeedJumperObserver$transformView$3", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
    }
}
