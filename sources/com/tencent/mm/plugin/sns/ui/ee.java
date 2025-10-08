package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ee extends com.tencent.mm.network.r0 {

    /* renamed from: d */
    public final /* synthetic */ SnsBaseGalleryUI f158474d;

    public ee(SnsBaseGalleryUI snsBaseGalleryUI) {
        this.f158474d = snsBaseGalleryUI;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        SnsMethodCalculate.markStartTimeMs("onNetworkChange", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$13");
        com.tencent.mm.sdk.platformtools.x3.h(new de(this));
        SnsMethodCalculate.markEndTimeMs("onNetworkChange", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$13");
    }
}
