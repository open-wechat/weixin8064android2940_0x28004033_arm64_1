package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z4 implements xu4.c0 {
    @Override // xu4.c0
    public String[] a() {
        SnsMethodCalculate.markStartTimeMs("getSQLs", "com.tencent.mm.plugin.sns.model.SnsCore$2");
        String[] strArr = com.tencent.mm.plugin.sns.storage.w2.f156425d;
        SnsMethodCalculate.markEndTimeMs("getSQLs", "com.tencent.mm.plugin.sns.model.SnsCore$2");
        return strArr;
    }
}
