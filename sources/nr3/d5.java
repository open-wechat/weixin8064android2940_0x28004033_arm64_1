package nr3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d5 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ f5 f313600d;

    public d5(f5 f5Var) {
        this.f313600d = f5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper$1");
        super.onAnimationStart(animator);
        this.f313600d.f313637f = true;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.helper.FlipCardAnimHelper$1");
    }
}
