package com.tencent.mm.plugin.sns.model;

import com.tencent.mapsdk.internal.km;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public class v4 extends com.tencent.mm.memory.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(l4 l4Var, com.tencent.mm.memory.u uVar) {
        super(uVar);
        Objects.requireNonNull(uVar);
    }

    @Override // com.tencent.mm.memory.f
    public int a() {
        SnsMethodCalculate.markStartTimeMs("getMaxPreLoadNums", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        SnsMethodCalculate.markEndTimeMs("getMaxPreLoadNums", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        return 3;
    }

    @Override // com.tencent.mm.memory.f
    public long b() {
        SnsMethodCalculate.markStartTimeMs("getMaxPreloadBytes", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        SnsMethodCalculate.markEndTimeMs("getMaxPreloadBytes", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        return -1L;
    }

    @Override // com.tencent.mm.memory.f
    public Comparable c() {
        SnsMethodCalculate.markStartTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        SnsMethodCalculate.markStartTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        com.tencent.mm.memory.t tVar = new com.tencent.mm.memory.t(km.f31538e, 240);
        SnsMethodCalculate.markEndTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        SnsMethodCalculate.markEndTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$19");
        return tVar;
    }
}
