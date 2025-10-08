package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class s7 implements k4 {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.statistics.o f154921a;

    /* renamed from: b, reason: collision with root package name */
    public final int f154922b;

    public s7(int i16) {
        this.f154922b = 0;
        this.f154922b = i16;
    }

    @Override // com.tencent.mm.plugin.sns.model.k4
    public com.tencent.mm.plugin.sns.statistics.o a() {
        SnsMethodCalculate.markStartTimeMs("getSnsBrowseInfoHelper", "com.tencent.mm.plugin.sns.model.TimelineContext");
        com.tencent.mm.plugin.sns.statistics.o oVar = this.f154921a;
        SnsMethodCalculate.markEndTimeMs("getSnsBrowseInfoHelper", "com.tencent.mm.plugin.sns.model.TimelineContext");
        return oVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.k4
    public int getScene() {
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.model.TimelineContext");
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.model.TimelineContext");
        return this.f154922b;
    }
}
