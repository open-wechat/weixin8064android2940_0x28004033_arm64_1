package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;
import wq4.mv5;

/* loaded from: classes4.dex */
public class v implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic$1");
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic$1");
        int i16 = ((mv5) obj).f405209i - ((mv5) obj2).f405209i;
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic$1");
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.model.AdSnsInfoStorageLogic$1");
        return i16;
    }
}
