package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qg implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsGalleryUI f160372d;

    public qg(SnsGalleryUI snsGalleryUI) {
        this.f160372d = snsGalleryUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI$1");
        this.f160372d.X6().f();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI$1");
    }
}
