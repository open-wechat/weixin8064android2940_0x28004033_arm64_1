package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import pp2.g5;
import pp2.ua;

/* loaded from: classes4.dex */
public final class l2 implements g5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f375891a;

    public l2(m2 m2Var) {
        this.f375891a = m2Var;
    }

    @Override // pp2.g5
    public final void a(ua uaVar) {
        SnsMethodCalculate.markStartTimeMs("onDone", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateAddFinderBtnInfo$1");
        com.tencent.mm.sdk.platformtools.x3.h(new k2(uaVar, this.f375891a));
        SnsMethodCalculate.markEndTimeMs("onDone", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateAddFinderBtnInfo$1");
    }
}
