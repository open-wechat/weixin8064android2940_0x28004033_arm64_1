package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes4.dex */
public class f7 implements Comparator {
    public f7(n7 n7Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsVideoService$2");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsVideoService$2");
        int i16 = -((int) (((aw0.t0) obj).f9951n - ((aw0.t0) obj2).f9951n));
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsVideoService$2");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsVideoService$2");
        return i16;
    }
}
