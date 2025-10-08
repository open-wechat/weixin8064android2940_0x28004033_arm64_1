package jy3;

import android.animation.ValueAnimator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d */
    public final /* synthetic */ ValueAnimator f284722d;

    /* renamed from: e */
    public final /* synthetic */ n f284723e;

    public k(n nVar, ValueAnimator valueAnimator) {
        this.f284723e = nVar;
        this.f284722d = valueAnimator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation$2");
        n nVar = this.f284723e;
        if (nVar.f284699d != null) {
            nVar.f284699d.b(((Float) this.f284722d.getAnimatedValue()).floatValue());
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeSimpleTwistAnimation$2");
    }
}
