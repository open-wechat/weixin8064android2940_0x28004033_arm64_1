package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f160461d;

    public rh(SnsInfoFlip snsInfoFlip) {
        this.f160461d = snsInfoFlip;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$1");
        SnsInfoFlip snsInfoFlip = this.f160461d;
        if (snsInfoFlip.f156547h != null) {
            int i16 = SnsInfoFlip.f157421c2;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            boolean z16 = snsInfoFlip.f157431u1;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            if (z16) {
                snsInfoFlip.f156547h.B0();
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$1");
    }
}
