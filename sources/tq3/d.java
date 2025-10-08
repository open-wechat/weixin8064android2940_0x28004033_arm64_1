package tq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$updateRecord$$inlined$sortByDescending$1");
        int iB = rh5.a.b(Long.valueOf(((b) obj2).c()), Long.valueOf(((b) obj).c()));
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$updateRecord$$inlined$sortByDescending$1");
        return iB;
    }
}
