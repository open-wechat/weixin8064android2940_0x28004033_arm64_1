package iv3;

import android.animation.ValueAnimator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class g3 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f272807d;

    public g3(d4 d4Var) {
        this.f272807d = d4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startAnim$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f16 != null ? f16.floatValue() : 0.0f;
        d4 d4Var = this.f272807d;
        RelativeLayout relativeLayoutH = d4Var.H();
        if (relativeLayoutH != null) {
            relativeLayoutH.setVisibility(0);
        }
        RelativeLayout relativeLayoutH2 = d4Var.H();
        if (relativeLayoutH2 != null) {
            SnsMethodCalculate.markStartTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
            int iA = is4.a.a(com.tencent.mm.sdk.platformtools.a3.f181960a, (float) (((1 - fFloatValue) * 53.0d) / 2));
            SnsMethodCalculate.markEndTimeMs("getDp", "com.tencent.mm.plugin.sns.ad.utils.ContextExtKt");
            relativeLayoutH2.setTranslationY(iA);
        }
        RelativeLayout relativeLayoutH3 = d4Var.H();
        if (relativeLayoutH3 != null) {
            relativeLayoutH3.setAlpha(fFloatValue);
        }
        ImageView imageViewF = d4Var.F();
        if (imageViewF != null) {
            imageViewF.setAlpha(fFloatValue);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$startAnim$1$1");
    }
}
