package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class j implements n04.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f350724a;

    public j(p pVar) {
        this.f350724a = pVar;
    }

    @Override // n04.w
    public final void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$1");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$Companion");
        StringBuilder sb6 = new StringBuilder("timelineVideoView setUICallback onDestroy, the tlId is ");
        sb6.append(str);
        sb6.append(", the timelineId is ");
        p pVar = this.f350724a;
        sb6.append(pVar.f350791d.Id);
        m2.s("AdDynamicViewDetailItem", sb6.toString(), null);
        if (!x8.K0(str) && kotlin.jvm.internal.o.b(str, pVar.f350791d.Id)) {
            SnsMethodCalculate.markStartTimeMs("access$setMHasPlayedVideo$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
            pVar.B = false;
            SnsMethodCalculate.markEndTimeMs("access$setMHasPlayedVideo$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem$initView$1");
    }
}
