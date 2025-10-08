package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Comparator;

/* loaded from: classes4.dex */
public class nm implements Comparator {
    public nm(pm pmVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        SnsInfo snsInfo = (SnsInfo) obj;
        SnsInfo snsInfo2 = (SnsInfo) obj2;
        SnsMethodCalculate.markStartTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        int i16 = snsInfo.localid;
        int i17 = snsInfo2.localid;
        int createTime = -1;
        if (i16 == i17 && i16 == -1) {
            createTime = snsInfo.getCreateTime() - snsInfo2.getCreateTime();
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        } else if (i16 == -1) {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        } else if (i17 == -1) {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
            createTime = 1;
        } else if (snsInfo.getHead() != snsInfo2.getHead()) {
            createTime = snsInfo2.getHead() - snsInfo.getHead();
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        } else if (snsInfo.getCreateTime() != snsInfo2.getCreateTime()) {
            createTime = snsInfo2.getCreateTime() - snsInfo.getCreateTime();
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        } else {
            SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
            createTime = 0;
        }
        SnsMethodCalculate.markEndTimeMs("compare", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapterHelper$1");
        return createTime;
    }
}
