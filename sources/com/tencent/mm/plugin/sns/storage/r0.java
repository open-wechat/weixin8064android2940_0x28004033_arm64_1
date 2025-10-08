package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r0 extends gl.h {
    public static final ht4.e0 B;

    static {
        new q0(null);
        B = gl.h.initAutoDBInfo(r0.class);
    }

    @Override // gl.h, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.AdPullRecordsInfo");
        return B;
    }
}
