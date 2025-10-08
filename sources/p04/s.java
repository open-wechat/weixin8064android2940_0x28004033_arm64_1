package p04;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import ph5.p0;

/* loaded from: classes7.dex */
public final class s extends o {
    @Override // p04.o
    public List c() {
        SnsMethodCalculate.markStartTimeMs("createSelectVisibleGroupHeaders", "com.tencent.mm.plugin.sns.ui.visiblerange.SnsSelectVisibleResCollector");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new q(2, 0, R.string.jbz, R.string.f48985jc1));
        arrayList.add(new q(2, 1, R.string.jbt, R.string.jbk));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new q(3, 0, R.string.jbz, R.string.f48984jc0));
        arrayList2.add(new q(3, 1, R.string.jbt, R.string.jbb));
        ArrayList arrayList3 = new ArrayList();
        p0 p0Var = p0.f327427d;
        arrayList3.add(new r(0, R.string.jbq, R.string.jbr, p0Var, null, null, 48, null));
        arrayList3.add(new r(1, R.string.jbo, R.string.jbp, p0Var, null, null, 48, null));
        arrayList3.add(new r(2, R.string.jbj, R.string.jbk, arrayList, null, null, 48, null));
        arrayList3.add(new r(3, R.string.jba, R.string.jbb, arrayList2, null, null, 48, null));
        SnsMethodCalculate.markEndTimeMs("createSelectVisibleGroupHeaders", "com.tencent.mm.plugin.sns.ui.visiblerange.SnsSelectVisibleResCollector");
        return arrayList3;
    }

    @Override // p04.o
    public int m(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSubHeaderTitleVisibility", "com.tencent.mm.plugin.sns.ui.visiblerange.SnsSelectVisibleResCollector");
        int i17 = 0;
        if (i16 != 0 && i16 != 1 && (i16 == 2 || i16 == 3)) {
            i17 = 8;
        }
        SnsMethodCalculate.markEndTimeMs("getSubHeaderTitleVisibility", "com.tencent.mm.plugin.sns.ui.visiblerange.SnsSelectVisibleResCollector");
        return i17;
    }
}
