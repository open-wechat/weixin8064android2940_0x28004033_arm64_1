package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k0 extends gl.g {
    public static final ht4.e0 D;

    static {
        new j0(null);
        D = gl.g.initAutoDBInfo(k0.class);
    }

    @Override // gl.g, ht4.f0
    public ht4.e0 getDBInfo() {
        SnsMethodCalculate.markStartTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo");
        SnsMethodCalculate.markEndTimeMs("getDBInfo", "com.tencent.mm.plugin.sns.storage.AdDynamicCanvasInfo");
        return D;
    }
}
