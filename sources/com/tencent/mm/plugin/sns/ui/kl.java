package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class kl implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsOnlineVideoActivity f159665d;

    public kl(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f159665d = snsOnlineVideoActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$13");
        this.f159665d.finish();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$13");
    }
}
