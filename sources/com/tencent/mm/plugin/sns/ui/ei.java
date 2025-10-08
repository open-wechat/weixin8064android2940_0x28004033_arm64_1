package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ei implements zy0.d {
    public ei(di diVar) {
    }

    @Override // zy0.d
    public void a(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onParseVideoError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$1");
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsGalleryAdapter", "onParseVideoError >> mediaId: %d, errCode: %d", Long.valueOf(j16), Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("onParseVideoError", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$1");
    }

    @Override // zy0.d
    public void b(long j16, yo.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onParseVideoSuccess", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryAdapter", "onParseVideoSuccess >> mediaId: %d", Long.valueOf(j16));
        SnsMethodCalculate.markEndTimeMs("onParseVideoSuccess", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter$1");
    }
}
