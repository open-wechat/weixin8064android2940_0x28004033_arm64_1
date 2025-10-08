package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;
import wq4.mv5;

/* loaded from: classes4.dex */
public class r5 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic$2");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic$2");
        int iCompare = Long.compare(((mv5) obj).f405209i, ((mv5) obj2).f405209i);
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic$2");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic$2");
        return iCompare;
    }
}
