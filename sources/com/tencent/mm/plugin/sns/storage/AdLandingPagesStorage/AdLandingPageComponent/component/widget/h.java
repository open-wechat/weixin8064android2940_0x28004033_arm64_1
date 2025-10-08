package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes13.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f155914d;

    public h(i iVar) {
        this.f155914d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$DecodeJob$4");
        i iVar = this.f155914d;
        if (u.o(iVar.f155917f) != null) {
            ((x) u.o(iVar.f155917f)).a(iVar.f155917f, 0);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$DecodeJob$4");
    }
}
