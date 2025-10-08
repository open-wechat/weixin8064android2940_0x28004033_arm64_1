package ay3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;
import wq4.q84;

/* loaded from: classes3.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateSnsCoverInfo$$inlined$sortBy$1");
        int iB = rh5.a.b(Float.valueOf(((q84) obj).f408109p.f409682e), Float.valueOf(((q84) obj2).f408109p.f409682e));
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.storage.cover.SnsCoverViewModel$updateSnsCoverInfo$$inlined$sortBy$1");
        return iB;
    }
}
