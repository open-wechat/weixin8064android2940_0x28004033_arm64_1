package gu3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import zt3.c;
import zt3.d;

/* loaded from: classes4.dex */
public class b extends zt3.b {

    /* renamed from: b, reason: collision with root package name */
    public int f256148b;

    public b(Context context) {
        super(context);
        this.f256148b = 0;
    }

    @Override // zt3.b, zt3.c
    public boolean a(View view, int i16, SnsInfo snsInfo, d dVar) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
        this.f256148b = i16;
        boolean zA = super.a(view, i16, snsInfo, dVar);
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
        return zA;
    }

    @Override // zt3.b
    public c d(SnsInfo snsInfo, d dVar) {
        ADInfo adInfo;
        SnsMethodCalculate.markStartTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
        SnsMethodCalculate.markStartTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
        hu3.a aVar = null;
        if (snsInfo == null || snsInfo.getAdXml() == null) {
            SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
        } else {
            try {
                adInfo = snsInfo.getAdInfo(this.f256148b);
            } catch (Throwable unused) {
            }
            if (adInfo != null && adInfo.adActionType == 11) {
                hu3.a aVar2 = new hu3.a();
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
                aVar = aVar2;
            } else {
                SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
            }
        }
        SnsMethodCalculate.markEndTimeMs("makeActionImpl", "com.tencent.mm.plugin.sns.ad.timeline.clicker.topic.AdFinderTopicCardActionWrapper");
        return aVar;
    }
}
