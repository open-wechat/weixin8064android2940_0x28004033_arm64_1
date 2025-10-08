package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class k5 implements k4 {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.statistics.o f154592a;

    /* renamed from: b, reason: collision with root package name */
    public final int f154593b;

    public k5(int i16) {
        this.f154593b = 0;
        this.f154593b = i16;
    }

    @Override // com.tencent.mm.plugin.sns.model.k4
    public com.tencent.mm.plugin.sns.statistics.o a() {
        SnsMethodCalculate.markStartTimeMs("getSnsBrowseInfoHelper", "com.tencent.mm.plugin.sns.model.SnsDetailContext");
        if (this.f154592a == null) {
            this.f154592a = new com.tencent.mm.plugin.sns.statistics.o();
        }
        com.tencent.mm.plugin.sns.statistics.o oVar = this.f154592a;
        SnsMethodCalculate.markEndTimeMs("getSnsBrowseInfoHelper", "com.tencent.mm.plugin.sns.model.SnsDetailContext");
        return oVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.k4
    public int getScene() {
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.model.SnsDetailContext");
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.model.SnsDetailContext");
        return this.f154593b;
    }
}
