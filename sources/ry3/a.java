package ry3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class a implements n04.w {

    /* renamed from: a */
    public final /* synthetic */ i f350676a;

    public a(i iVar) {
        this.f350676a = iVar;
    }

    @Override // n04.w
    public final void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$initView$1");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$Companion");
        StringBuilder sb6 = new StringBuilder("timelineVideoView setUICallback onDestroy, the tlId is ");
        sb6.append(str);
        sb6.append(", the timelineId is ");
        i iVar = this.f350676a;
        sb6.append(iVar.f350791d.Id);
        m2.s("AdCombineGridDetailItem", sb6.toString(), null);
        if (!x8.K0(str) && kotlin.jvm.internal.o.b(str, iVar.f350791d.Id)) {
            iVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setMHasPlayedVideo", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            iVar.f350721y = false;
            SnsMethodCalculate.markEndTimeMs("setMHasPlayedVideo", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$initView$1");
    }
}
