package an3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;

/* loaded from: classes14.dex */
public final class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseBoxDialogView f4652d;

    public d(BaseBoxDialogView baseBoxDialogView) {
        this.f4652d = baseBoxDialogView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this.f4652d.setBackgroundTranslationY(((Float) animatedValue).floatValue());
    }
}
