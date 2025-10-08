package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class j0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$triggerVideoPlay$$inlined$sortByDescending$1");
        int iB = rh5.a.b((Float) ((oh5.l) obj2).f319908e, (Float) ((oh5.l) obj).f319908e);
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$triggerVideoPlay$$inlined$sortByDescending$1");
        return iB;
    }
}
