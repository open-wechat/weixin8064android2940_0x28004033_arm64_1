package ru3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import n04.w;

/* loaded from: classes4.dex */
public class f implements w {

    /* renamed from: a */
    public final /* synthetic */ j f349686a;

    public f(j jVar) {
        this.f349686a = jVar;
    }

    @Override // n04.w
    public void l(String str) {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$2");
        if (!x8.K0(str)) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            j jVar = this.f349686a;
            String str2 = jVar.f349690u;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            if (str.equals(str2)) {
                StringBuilder sb6 = new StringBuilder("playOnlineVideo: timelineVideoView setUICallback onDestroy, the tlId is ");
                sb6.append(str);
                sb6.append(", the timelineId is ");
                SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                String str3 = jVar.f349690u;
                SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                sb6.append(str3);
                m2.s("SnsAd.AdSightTimeLineItem", sb6.toString(), null);
                jVar.J();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem$2");
    }
}
