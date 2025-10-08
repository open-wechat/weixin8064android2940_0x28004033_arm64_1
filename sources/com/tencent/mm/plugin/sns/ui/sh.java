package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class sh implements tw4.e8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f160570a;

    public sh(SnsInfoFlip snsInfoFlip) {
        this.f160570a = snsInfoFlip;
    }

    @Override // tw4.e8
    public void a() {
        SnsMethodCalculate.markStartTimeMs("singleClickOver", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$2");
        int i16 = SnsInfoFlip.f157421c2;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        SnsInfoFlip snsInfoFlip = this.f160570a;
        boolean z16 = snsInfoFlip.f157433w1;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
        if (z16) {
            SnsInfoFlip.E(snsInfoFlip);
        }
        SnsMethodCalculate.markEndTimeMs("singleClickOver", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$2");
    }

    @Override // tw4.e8
    public void b() {
        SnsMethodCalculate.markStartTimeMs("exitDirectly", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$2");
        SnsInfoFlip.E(this.f160570a);
        SnsMethodCalculate.markEndTimeMs("exitDirectly", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$2");
    }
}
