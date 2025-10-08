package com.tencent.mm.plugin.sns.ui.item;

import android.animation.Animator;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w extends cv3.f {

    /* renamed from: e */
    public final /* synthetic */ FullCardAdTimeLineItemNew f159516e;

    public w(FullCardAdTimeLineItemNew fullCardAdTimeLineItemNew) {
        this.f159516e = fullCardAdTimeLineItemNew;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$1");
        mv3.e eVar = this.f159516e.f159412z.f386243h;
        if (eVar != null) {
            eVar.c(0L);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew$1");
    }
}
