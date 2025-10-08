package an3;

import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseBoxDialogView f4664d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f4665e;

    public i(BaseBoxDialogView baseBoxDialogView, float f16, float f17) {
        this.f4664d = baseBoxDialogView;
        this.f4665e = f16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        BaseBoxDialogView baseBoxDialogView = this.f4664d;
        View view = baseBoxDialogView.f149352n;
        if (view == null) {
            kotlin.jvm.internal.o.o("dialogContainer");
            throw null;
        }
        baseBoxDialogView.i(view.getTranslationY());
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        float f16 = this.f4665e;
        baseBoxDialogView.setBackgroundTranslationY(f16 + ((0.0f - f16) * fFloatValue));
    }
}
