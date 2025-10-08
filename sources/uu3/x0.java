package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x0 implements av3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f376074a;

    public x0(z0 z0Var) {
        this.f376074a = z0Var;
    }

    @Override // av3.a
    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$videoCallbackHelper$1");
        SnsMethodCalculate.markStartTimeMs("access$hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        z0 z0Var = this.f376074a;
        z0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        boolean z16 = z0Var.C;
        SnsMethodCalculate.markEndTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("access$hasEndCover", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        boolean z17 = !z16;
        SnsMethodCalculate.markEndTimeMs("shouldLoopPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$videoCallbackHelper$1");
        return z17;
    }
}
