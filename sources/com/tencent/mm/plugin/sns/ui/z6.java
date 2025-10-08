package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class z6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f161783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OfflineVideoView f161784e;

    public z6(OfflineVideoView offlineVideoView, String str) {
        this.f161784e = offlineVideoView;
        this.f161783d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$1");
        OfflineVideoView offlineVideoView = this.f161784e;
        if (offlineVideoView.f156679h != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineVideoView", "%d fresh thumb image", Integer.valueOf(hashCode()));
            offlineVideoView.f156679h.setImageBitmap(com.tencent.mm.sdk.platformtools.j.a(this.f161783d, 1.0f));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$1");
    }
}
