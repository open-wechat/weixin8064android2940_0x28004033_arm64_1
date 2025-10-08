package nr3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r5 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f313830d;

    public r5(u5 u5Var) {
        this.f313830d = u5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper$1");
        super.onAnimationStart(animator);
        u5 u5Var = this.f313830d;
        u5Var.f313879f = true;
        if (u5.a(u5Var) != null) {
            u5.a(u5Var).b();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper$1");
    }
}
