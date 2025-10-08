package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ii implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ji f158827d;

    public ii(di diVar, ji jiVar) {
        this.f158827d = jiVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$5");
        ji jiVar = this.f158827d;
        jiVar.f159586b.setVisibility(8);
        jiVar.f159587c.setVisibility(8);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$5");
    }
}
