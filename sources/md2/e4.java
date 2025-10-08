package md2;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class e4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f304016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f304017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f304018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.e0 f304019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f304020h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f304021i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f304022m;

    public e4(int i16, View view, kotlin.jvm.internal.e0 e0Var, kotlin.jvm.internal.e0 e0Var2, di5.l lVar, int i17, int i18) {
        this.f304016d = i16;
        this.f304017e = view;
        this.f304018f = e0Var;
        this.f304019g = e0Var2;
        this.f304020h = lVar;
        this.f304021i = i17;
        this.f304022m = i18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        int i16 = this.f304016d;
        boolean zB = kotlin.jvm.internal.o.b(animatedValue, Integer.valueOf(i16));
        di5.l lVar = this.f304020h;
        kotlin.jvm.internal.e0 e0Var = this.f304019g;
        kotlin.jvm.internal.e0 e0Var2 = this.f304018f;
        View view = this.f304017e;
        if (zB) {
            view.getLayoutParams().width = i16;
            view.requestLayout();
            e0Var2.f292774d = 1.0f;
            if (!(1.0f == e0Var.f292774d) && lVar != null) {
                lVar.invoke(Float.valueOf(1.0f));
            }
            e0Var.f292774d = e0Var2.f292774d;
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Object animatedValue2 = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue2).intValue();
        view.requestLayout();
        e0Var2.f292774d = (view.getLayoutParams().width - this.f304021i) / this.f304022m;
        float f16 = e0Var2.f292774d;
        if (!(f16 == e0Var.f292774d) && lVar != null) {
            lVar.invoke(Float.valueOf(f16));
        }
        e0Var.f292774d = e0Var2.f292774d;
    }
}
