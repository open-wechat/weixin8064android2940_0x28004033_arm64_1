package iv3;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class p1 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f272940d;

    public p1(q1 q1Var) {
        this.f272940d = q1Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerNumAnim$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        q1 q1Var = this.f272940d;
        TextView textViewN = q1Var.N();
        if (textViewN != null) {
            textViewN.setScaleX(fFloatValue);
        }
        TextView textViewN2 = q1Var.N();
        if (textViewN2 != null) {
            textViewN2.setScaleY(fFloatValue);
        }
        TextView textViewN3 = q1Var.N();
        if (textViewN3 != null) {
            textViewN3.setAlpha(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdContinuousLikeComponent$triggerNumAnim$1");
    }
}
