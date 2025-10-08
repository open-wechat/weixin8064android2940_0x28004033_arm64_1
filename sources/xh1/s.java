package xh1;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f423775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f423776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f423777f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f423778g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f423779h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f423780i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ float f423781m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f423782n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ float f423783o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ float f423784p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f423785q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f423786r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float f423787s;

    public s(int i16, View view, boolean z16, View view2, View view3, int i17, float f16, float f17, float f18, float f19, boolean z17, float f26, float f27) {
        this.f423775d = i16;
        this.f423776e = view;
        this.f423777f = z16;
        this.f423778g = view2;
        this.f423779h = view3;
        this.f423780i = i17;
        this.f423781m = f16;
        this.f423782n = f17;
        this.f423783o = f18;
        this.f423784p = f19;
        this.f423785q = z17;
        this.f423786r = f26;
        this.f423787s = f27;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        float interpolation;
        kotlin.jvm.internal.o.g(it, "it");
        float animatedFraction = it.getAnimatedFraction();
        u uVar = u.f423793a;
        View view = this.f423776e;
        int i16 = this.f423775d;
        if (i16 == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator", "updateContentViewAlpha", "(ILandroid/view/View;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator", "updateContentViewAlpha", "(ILandroid/view/View;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            if (animatedFraction >= 0.9f) {
                interpolation = uVar.a().getInterpolation(1.0f - ((animatedFraction - 0.9f) / (1 - 0.9f)));
                if (!this.f423777f) {
                    ((zh1.x) ((oh5.n) u.f423795c).getValue()).S(1.0f - interpolation);
                }
            } else {
                interpolation = 1.0f;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(interpolation));
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator", "updateContentViewAlpha", "(ILandroid/view/View;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator", "updateContentViewAlpha", "(ILandroid/view/View;FZ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view2 = this.f423778g;
        if (view2 != null) {
            float f16 = i16 == 1 ? animatedFraction : 1.0f - animatedFraction;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(f16));
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator", "updateBgViewAlpha", "(ILandroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimator", "updateBgViewAlpha", "(ILandroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        int i17 = u.f423794b;
        float f17 = this.f423780i;
        int i18 = (i17 & 16777215) | (((int) (i16 == 1 ? f17 * animatedFraction : f17 * (1.0f - animatedFraction))) << 24);
        View view3 = this.f423779h;
        if (view3 != null) {
            view3.setBackgroundColor(i18);
        }
        float f18 = this.f423782n;
        float f19 = this.f423781m;
        View view4 = this.f423776e;
        view4.setScaleX(((f18 - f19) * animatedFraction) + f19);
        float f26 = this.f423784p;
        float f27 = this.f423783o;
        view4.setScaleY(f27 + ((f26 - f27) * animatedFraction));
        if (this.f423785q) {
            float f28 = this.f423787s;
            float f29 = this.f423786r;
            float fMax = Math.max((view4.getHeight() - (f29 + ((f28 - f29) * animatedFraction))) / 2.0f, 0.0f);
            float fIntValue = i16 == 1 ? (((Number) ((oh5.n) u.f423796d).getValue()).intValue() / f19) * (1 - animatedFraction) : (((Number) ((oh5.n) u.f423796d).getValue()).intValue() / f18) * animatedFraction;
            view4.setClipToOutline(true);
            view4.setOutlineProvider(new r(fMax, fIntValue));
        }
    }
}
