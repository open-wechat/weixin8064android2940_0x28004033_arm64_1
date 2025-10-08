package ry3;

import android.graphics.drawable.ColorDrawable;
import android.view.animation.Animation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ u0 f350775a;

    public s0(u0 u0Var) {
        this.f350775a = u0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$1");
        u0 u0Var = this.f350775a;
        v0.l(u0Var.f350790a).setVisibility(8);
        v0.l(u0Var.f350790a).setImageDrawable(new ColorDrawable(v0.l(u0Var.f350790a).getResources().getColor(R.color.d)));
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem$3$1");
    }
}
