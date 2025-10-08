package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Objects;

/* loaded from: classes4.dex */
public class u4 extends com.tencent.mm.memory.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(l4 l4Var, com.tencent.mm.memory.c cVar) {
        super(cVar);
        Objects.requireNonNull(cVar);
    }

    @Override // com.tencent.mm.memory.f
    public int a() {
        SnsMethodCalculate.markStartTimeMs("getMaxPreLoadNums", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        SnsMethodCalculate.markEndTimeMs("getMaxPreLoadNums", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        return -1;
    }

    @Override // com.tencent.mm.memory.f
    public long b() {
        SnsMethodCalculate.markStartTimeMs("getMaxPreloadBytes", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        SnsMethodCalculate.markEndTimeMs("getMaxPreloadBytes", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        return 10485760L;
    }

    @Override // com.tencent.mm.memory.f
    public Comparable c() {
        SnsMethodCalculate.markStartTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        SnsMethodCalculate.markStartTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        Integer numValueOf = Integer.valueOf(is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 120) * is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 120));
        SnsMethodCalculate.markEndTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        SnsMethodCalculate.markEndTimeMs("getPreLoadSize", "com.tencent.mm.plugin.sns.model.SnsCore$18");
        return numValueOf;
    }
}
