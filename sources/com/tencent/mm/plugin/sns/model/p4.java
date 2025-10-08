package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p4 implements xu4.c0 {
    @Override // xu4.c0
    public String[] a() {
        SnsMethodCalculate.markStartTimeMs("getSQLs", "com.tencent.mm.plugin.sns.model.SnsCore$13");
        String[] strArr = com.tencent.mm.plugin.sns.storage.f2.f156256e;
        SnsMethodCalculate.markEndTimeMs("getSQLs", "com.tencent.mm.plugin.sns.model.SnsCore$13");
        return strArr;
    }
}
