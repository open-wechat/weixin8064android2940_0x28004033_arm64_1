package uz3;

import android.graphics.drawable.ColorDrawable;
import android.view.animation.Animation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.item.r0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ r0 f377157a;

    public v(x xVar, r0 r0Var) {
        this.f377157a = r0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$1");
        r0 r0Var = this.f377157a;
        r0Var.Q0.setVisibility(8);
        r0Var.Q0.setImageDrawable(new ColorDrawable(r0Var.Q0.getContext().getResources().getColor(R.color.d)));
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$1");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem$3$1");
    }
}
