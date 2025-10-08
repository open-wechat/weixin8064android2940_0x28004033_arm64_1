package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class yh implements tw4.b8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f161743a;

    public yh(SnsInfoFlip snsInfoFlip) {
        this.f161743a = snsInfoFlip;
    }

    @Override // tw4.b8
    public void a() {
        SnsMethodCalculate.markStartTimeMs("longClickOver", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$8");
        int i16 = SnsInfoFlip.f157421c2;
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        this.f161743a.T();
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsMethodCalculate.markEndTimeMs("longClickOver", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$8");
    }
}
