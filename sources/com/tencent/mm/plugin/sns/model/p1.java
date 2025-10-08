package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p1 implements mn0.g {
    public p1(i1 i1Var) {
    }

    @Override // mn0.g
    public int a(Object obj) {
        int iD;
        SnsMethodCalculate.markStartTimeMs("sizeOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$1");
        com.tencent.mm.memory.r rVar = (com.tencent.mm.memory.r) obj;
        SnsMethodCalculate.markStartTimeMs("sizeOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$1");
        if (rVar == null) {
            SnsMethodCalculate.markEndTimeMs("sizeOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$1");
            iD = 0;
        } else {
            iD = rVar.d();
            SnsMethodCalculate.markEndTimeMs("sizeOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$1");
        }
        SnsMethodCalculate.markEndTimeMs("sizeOf", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$1");
        return iD;
    }
}
