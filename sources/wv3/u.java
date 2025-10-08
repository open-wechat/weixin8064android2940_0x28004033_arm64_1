package wv3;

import android.animation.Animator;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class u extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShakeCoverView f417629e;

    public u(ShakeCoverView shakeCoverView) {
        this.f417629e = shakeCoverView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$4");
        int i16 = ShakeCoverView.C;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        ViewGroup viewGroup = this.f417629e.f154045g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView");
        viewGroup.setVisibility(4);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.shakead.ShakeCoverView$4");
    }
}
