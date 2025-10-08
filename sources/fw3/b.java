package fw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.x1;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager$cleanSnsDraftDir$$inlined$sortedByDescending$1");
        int iB = rh5.a.b(Long.valueOf(((x1) obj2).f199921e), Long.valueOf(((x1) obj).f199921e));
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.clean.SnsPostMediaCleanManager$cleanSnsDraftDir$$inlined$sortedByDescending$1");
        return iB;
    }
}
