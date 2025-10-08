package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public class x4 extends com.tencent.mm.memory.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4(l4 l4Var, com.tencent.mm.memory.i iVar) {
        super(iVar);
        Objects.requireNonNull(iVar);
    }

    @Override // com.tencent.mm.memory.f
    public int a() {
        SnsMethodCalculate.markStartTimeMs("getMaxPreLoadNums", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        SnsMethodCalculate.markEndTimeMs("getMaxPreLoadNums", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        return 5;
    }

    @Override // com.tencent.mm.memory.f
    public long b() {
        SnsMethodCalculate.markStartTimeMs("getMaxPreloadBytes", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        SnsMethodCalculate.markEndTimeMs("getMaxPreloadBytes", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        return 0L;
    }

    @Override // com.tencent.mm.memory.f
    public Comparable c() {
        SnsMethodCalculate.markStartTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        SnsMethodCalculate.markStartTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        SnsMethodCalculate.markEndTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        SnsMethodCalculate.markEndTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$20");
        return 1024;
    }
}
