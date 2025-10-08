package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;
import java.util.Map;

/* loaded from: classes4.dex */
public class t5 implements Comparator {
    public t5(w5 w5Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsLRUMap$1");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsLRUMap$1");
        int iCompareTo = ((v5) ((Map.Entry) obj).getValue()).f154961b.compareTo(((v5) ((Map.Entry) obj2).getValue()).f154961b);
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsLRUMap$1");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsLRUMap$1");
        return iCompareTo;
    }
}
