package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r4 implements xu4.c0 {
    @Override // xu4.c0
    public String[] a() {
        SnsMethodCalculate.markStartTimeMs("getSQLs", "com.tencent.mm.plugin.sns.model.SnsCore$15");
        com.tencent.mm.plugin.sns.storage.t1 t1Var = com.tencent.mm.plugin.sns.storage.v1.f156413g;
        SnsMethodCalculate.markStartTimeMs("getSQL_CREATE", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getSQL_CREATE$cp", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        SnsMethodCalculate.markEndTimeMs("access$getSQL_CREATE$cp", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage");
        String[] strArr = com.tencent.mm.plugin.sns.storage.v1.f156414h;
        SnsMethodCalculate.markEndTimeMs("getSQL_CREATE", "com.tencent.mm.plugin.sns.storage.SnsCoverStorage$Companion");
        SnsMethodCalculate.markEndTimeMs("getSQLs", "com.tencent.mm.plugin.sns.model.SnsCore$15");
        return strArr;
    }
}
