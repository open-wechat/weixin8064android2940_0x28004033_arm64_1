package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class a7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f157994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OfflineVideoView f157995e;

    public a7(OfflineVideoView offlineVideoView, String str) {
        this.f157995e = offlineVideoView;
        this.f157994d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$2");
        this.f157995e.j(this.f157994d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.OfflineVideoView$2");
    }
}
