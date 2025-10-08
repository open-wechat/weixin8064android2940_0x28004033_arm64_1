package uu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class c implements com.tencent.mm.plugin.sns.ui.widget.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375703a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f375704b;

    public c(SnsInfo snsInfo, o0 o0Var) {
        this.f375703a = snsInfo;
        this.f375704b = o0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.f
    public void a(boolean z16, Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$11");
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$11");
        String strT0 = pw3.x0.t0(this.f375703a.field_snsId);
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f375704b.j(), "dynamic_feed_report isAttached = false ! snsId = " + strT0, null);
        }
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$11");
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$11");
    }
}
