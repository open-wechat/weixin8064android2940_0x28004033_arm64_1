package iv3;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c4 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f272737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f272738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d4 f272739f;

    public c4(int i16, int i17, d4 d4Var) {
        this.f272737d = i16;
        this.f272738e = i17;
        this.f272739f = d4Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$triggerCheerContainerAnim$1");
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Float f16 = animatedValue instanceof Float ? (Float) animatedValue : null;
        int iC = x3.b.c(this.f272737d, this.f272738e, f16 != null ? f16.floatValue() : 0.0f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        SnsMethodCalculate.markStartTimeMs("access$getGlobalGoldColor$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        d4 d4Var = this.f272739f;
        int i16 = d4Var.L;
        SnsMethodCalculate.markEndTimeMs("access$getGlobalGoldColor$p", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(x3.b.c(iC, i16, 0.2f)));
        stateListDrawable.addState(new int[0], new ColorDrawable(iC));
        LinearLayout linearLayoutM = d4Var.M();
        if (linearLayoutM != null) {
            linearLayoutM.setBackground(stateListDrawable);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$triggerCheerContainerAnim$1");
    }
}
