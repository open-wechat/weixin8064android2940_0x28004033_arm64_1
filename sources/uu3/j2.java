package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j2 implements nr3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m2 f375851a;

    public j2(m2 m2Var) {
        this.f375851a = m2Var;
    }

    @Override // nr3.a
    public final void a(long j16, int i16, boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateActionBtnText$2");
        if (z16) {
            kotlin.jvm.internal.o.d(str);
            SnsMethodCalculate.markStartTimeMs("access$updateNewOrderUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            this.f375851a.b0(str);
            SnsMethodCalculate.markEndTimeMs("access$updateNewOrderUI", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$updateActionBtnText$2");
    }
}
