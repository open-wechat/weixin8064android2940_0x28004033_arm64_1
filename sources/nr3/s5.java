package nr3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s5 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f313844d;

    public s5(u5 u5Var) {
        this.f313844d = u5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper$2");
        super.onAnimationEnd(animator);
        u5 u5Var = this.f313844d;
        u5Var.f313879f = false;
        if (u5.a(u5Var) != null) {
            u5.a(u5Var).a();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.helper.ShakeAdFlipCardAnimHelper$2");
    }
}
