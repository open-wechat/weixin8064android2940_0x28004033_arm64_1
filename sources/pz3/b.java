package pz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;
import kotlin.jvm.internal.o;
import nz3.p;

/* loaded from: classes4.dex */
public final class b implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveSnsInfoComparator");
        p o16 = (p) obj;
        p o26 = (p) obj2;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveSnsInfoComparator");
        o.g(o16, "o1");
        o.g(o26, "o2");
        int i16 = o26.getCreateTime() != o16.getCreateTime() ? o.i(o26.getCreateTime(), o16.getCreateTime()) : o26.f1().compareTo(o16.f1());
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveSnsInfoComparator");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.improve.repository.ImproveSnsInfoComparator");
        return i16;
    }
}
