package rr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final class a0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage$getUISortedDataList$lambda$9$$inlined$compareBy$1");
        int iB = rh5.a.b(Integer.valueOf(((s) obj).d()), Integer.valueOf(((s) obj2).d()));
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardStorage$getUISortedDataList$lambda$9$$inlined$compareBy$1");
        return iB;
    }
}
