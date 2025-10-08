package j43;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.tencent.mm.plugin.masssend.ui.MassMaskAnimLinearLayout;

/* loaded from: classes3.dex */
public final class g implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassMaskAnimLinearLayout f276678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MassMaskAnimLinearLayout f276679e;

    public g(MassMaskAnimLinearLayout massMaskAnimLinearLayout, MassMaskAnimLinearLayout massMaskAnimLinearLayout2) {
        this.f276678d = massMaskAnimLinearLayout;
        this.f276679e = massMaskAnimLinearLayout2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        MassMaskAnimLinearLayout massMaskAnimLinearLayout = this.f276679e;
        Rect rect = massMaskAnimLinearLayout.f139747e;
        MassMaskAnimLinearLayout massMaskAnimLinearLayout2 = this.f276678d;
        massMaskAnimLinearLayout2.getGlobalVisibleRect(rect);
        massMaskAnimLinearLayout.f139747e.top = massMaskAnimLinearLayout2.getTop();
        massMaskAnimLinearLayout.f139747e.bottom = massMaskAnimLinearLayout2.getBottom();
        Object animatedValue = animation.getAnimatedValue("alpha");
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        massMaskAnimLinearLayout.f139748f.setAlpha((int) (255 * ((Float) animatedValue).floatValue()));
        massMaskAnimLinearLayout.postInvalidate();
    }
}
