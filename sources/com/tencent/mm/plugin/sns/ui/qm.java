package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes4.dex */
public class qm implements Comparator {
    public qm(rm rmVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
        int createTime = -1;
        if (snsInfo.localid == -1) {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
        } else if (snsInfo2.localid == -1) {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
            createTime = 1;
        } else if (snsInfo.getHead() != snsInfo2.getHead()) {
            createTime = snsInfo2.getHead() - snsInfo.getHead();
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
        } else if (snsInfo.getCreateTime() != snsInfo2.getCreateTime()) {
            createTime = snsInfo2.getCreateTime() - snsInfo.getCreateTime();
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
        } else {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
            createTime = 0;
        }
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterSearchHelper$1");
        return createTime;
    }
}
