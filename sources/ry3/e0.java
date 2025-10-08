package ry3;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e0 extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ l0 f350705e;

    public e0(l0 l0Var) {
        this.f350705e = l0Var;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        l0 l0Var = this.f350705e;
        vu3.f fVar = l0Var.f350734u;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
        if (fVar.f386243h != null) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew");
            l0Var.f350734u.f386243h.c(0L);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.detail.item.FullCardAdDetailItemNew$1");
    }
}
