package he2;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f260749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f260750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f260751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f260752g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Continuation f260753h;

    public a0(View view, int i16, boolean z16, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f260749d = view;
        this.f260750e = i16;
        this.f260751f = z16;
        this.f260752g = c0Var;
        this.f260753h = continuation;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = 1;
        this.f260749d.setTranslationX(this.f260750e * (f16 - fFloatValue));
        if (this.f260751f) {
            View view = this.f260749d;
            float f17 = f16 * fFloatValue;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f17));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentAnimation$startAnim$2$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentAnimation$startAnim$2$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (kotlin.jvm.internal.o.b(it.getAnimatedValue(), Float.valueOf(1.0f))) {
            kotlin.jvm.internal.c0 c0Var = this.f260752g;
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            Result.Companion companion = Result.INSTANCE;
            this.f260753h.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        }
    }
}
