package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OfflineVideoView f158362d;

    public d7(OfflineVideoView offlineVideoView) {
        this.f158362d = offlineVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$5");
        OfflineVideoView offlineVideoView = this.f158362d;
        if (OfflineVideoView.c(offlineVideoView) != null && OfflineVideoView.c(offlineVideoView).getVisibility() != 8) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d hide loading.", Integer.valueOf(offlineVideoView.hashCode()));
            OfflineVideoView.c(offlineVideoView).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$5");
    }
}
