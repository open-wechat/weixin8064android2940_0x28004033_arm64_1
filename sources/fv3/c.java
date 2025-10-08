package fv3;

import android.animation.Animator;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f233841e;

    public c(TextView textView) {
        this.f233841e = textView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$doDisappearAnim$1");
        o.g(animation, "animation");
        this.f233841e.setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adconsultbar.SnsAdConsultBarView$doDisappearAnim$1");
    }
}
