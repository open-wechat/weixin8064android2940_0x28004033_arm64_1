package an3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseBoxDialogView f4643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f4645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f4646g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f4647h;

    public b(BaseBoxDialogView baseBoxDialogView, boolean z16, float f16, float f17, float f18) {
        this.f4643d = baseBoxDialogView;
        this.f4644e = z16;
        this.f4645f = f16;
        this.f4646g = f17;
        this.f4647h = f18;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        int i16 = BaseBoxDialogView.f149342y1;
        BaseBoxDialogView baseBoxDialogView = this.f4643d;
        View view = baseBoxDialogView.f149352n;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        view.setTranslationY(fFloatValue);
        baseBoxDialogView.i(fFloatValue);
        float f16 = (this.f4644e ? baseBoxDialogView.f149366u1 : baseBoxDialogView.f149364t1).f4641b;
        baseBoxDialogView.getClass();
        float f17 = this.f4645f;
        float f18 = ((fFloatValue - f17) * 1.0f) / (this.f4646g - f17);
        float f19 = this.f4647h;
        baseBoxDialogView.setBackgroundTranslationY(f19 + (f18 * (f16 - f19)));
    }
}
