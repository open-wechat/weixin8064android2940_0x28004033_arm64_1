package qw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes4.dex */
public class c implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iCompare;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode$MarketTagComparator");
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode$MarketTagComparator");
        try {
            iCompare = Integer.compare(dVar.f340683f, dVar2.f340683f);
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode$MarketTagComparator");
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode$MarketTagComparator");
            iCompare = 0;
        }
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketTagNode$MarketTagComparator");
        return iCompare;
    }
}
