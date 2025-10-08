package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class be implements com.tencent.mm.plugin.sns.model.h0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f158149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsAdStreamVideoPlayUI f158150e;

    public be(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI, String str) {
        this.f158150e = snsAdStreamVideoPlayUI;
        this.f158149d = str;
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
        String str2 = this.f158149d;
        if (!com.tencent.mm.sdk.platformtools.x8.N0(str, str2) && str.equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdStreamVideoPlayUI", "download image finish %s", str);
            int i17 = SnsAdStreamVideoPlayUI.L;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI = this.f158150e;
            String str3 = snsAdStreamVideoPlayUI.f157039n;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI");
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str3, null);
            if (bitmapF != null) {
                SnsAdStreamVideoPlayUI.K6(snsAdStreamVideoPlayUI).setCover(bitmapF);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$CDNMediaDownloadListener");
    }
}
