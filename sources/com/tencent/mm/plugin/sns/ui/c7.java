package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OfflineVideoView f158297d;

    public c7(OfflineVideoView offlineVideoView) {
        this.f158297d = offlineVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$4");
        OfflineVideoView offlineVideoView = this.f158297d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d show loading. downloadMode %d", Integer.valueOf(offlineVideoView.hashCode()), Integer.valueOf(offlineVideoView.hashCode()));
        if (OfflineVideoView.c(offlineVideoView) != null && OfflineVideoView.c(offlineVideoView).getVisibility() != 0) {
            OfflineVideoView.c(offlineVideoView).setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$4");
    }
}
