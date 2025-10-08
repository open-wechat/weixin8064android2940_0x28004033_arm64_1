package tu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class j implements n04.w {

    /* renamed from: a */
    public final /* synthetic */ k f367047a;

    public j(k kVar) {
        this.f367047a = kVar;
    }

    @Override // n04.w
    public final void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$playSightVideo$1");
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$Companion");
        StringBuilder sb6 = new StringBuilder("timelineVideoView setUICallback onDestroy, the tlId is ");
        sb6.append(str);
        sb6.append(", the timelineId is ");
        SnsMethodCalculate.markStartTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        k kVar = this.f367047a;
        String str2 = kVar.f367054z;
        SnsMethodCalculate.markEndTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        sb6.append(str2);
        m2.s("AdCombineGridCardItem", sb6.toString(), null);
        if (!x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            String str3 = kVar.f367054z;
            SnsMethodCalculate.markEndTimeMs("access$getMTimelineId$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            if (kotlin.jvm.internal.o.b(str, str3)) {
                SnsMethodCalculate.markStartTimeMs("access$setPlayingSight$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
                kVar.f367051w = false;
                SnsMethodCalculate.markEndTimeMs("access$setPlayingSight$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
                SnsMethodCalculate.markStartTimeMs("access$getMViewLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
                a0 a0Var = kVar.A;
                SnsMethodCalculate.markEndTimeMs("access$getMViewLogic$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
                if (a0Var != null) {
                    a0Var.m(l.f367058g);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$playSightVideo$1");
    }
}
