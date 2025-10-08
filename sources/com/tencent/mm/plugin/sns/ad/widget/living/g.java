package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153932d;

    public g(AdLivingStreamContainer adLivingStreamContainer) {
        this.f153932d = adLivingStreamContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$doEnterAdLiveRoom$1");
        this.f153932d.i();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$doEnterAdLiveRoom$1");
    }
}
