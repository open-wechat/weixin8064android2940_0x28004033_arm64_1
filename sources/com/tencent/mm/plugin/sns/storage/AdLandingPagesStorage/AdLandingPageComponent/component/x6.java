package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.autogen.events.SnsAdQRBtnDownloadEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.ev;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class x6 implements mx3.e0 {

    /* renamed from: a */
    public final WeakReference f156080a;

    public x6(y6 y6Var, boolean z16) {
        this.f156080a = new WeakReference(y6Var);
    }

    @Override // mx3.e0
    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$DownloadSmallFileTaskCallBack");
        y6 y6Var = (y6) this.f156080a.get();
        if (y6Var != null) {
            y6Var.x();
            y6Var.D = str;
            SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
            SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
            nx3.f0 f0Var = y6Var.C;
            if (f0Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
                String str2 = f0Var.f315144s1;
                SnsMethodCalculate.markStartTimeMs("publishDownloadEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
                SnsAdQRBtnDownloadEvent snsAdQRBtnDownloadEvent = new SnsAdQRBtnDownloadEvent();
                String strX = y6Var.x();
                ev evVar = snsAdQRBtnDownloadEvent.f52138g;
                evVar.f212748a = strX;
                evVar.f212749b = str2;
                evVar.f212750c = str;
                evVar.f212751d = 0;
                snsAdQRBtnDownloadEvent.e();
                SnsMethodCalculate.markEndTimeMs("publishDownloadEvent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("SnsAd.AdLandingPageQRCodeBtnComp", "qrCodeBtnComp is null in weak ref", null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$DownloadSmallFileTaskCallBack");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$DownloadSmallFileTaskCallBack");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$DownloadSmallFileTaskCallBack");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$DownloadSmallFileTaskCallBack");
        com.tencent.mm.sdk.platformtools.m2.e("SnsAd.AdLandingPageQRCodeBtnComp", "there is something error happening when downloading qr image.", null);
        y6 y6Var = (y6) this.f156080a.get();
        if (y6Var != null) {
            SnsMethodCalculate.markStartTimeMs("removeQRCodeTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
            ((rd5.t0) rd5.t0.f344539d).B(new w6(y6Var));
            SnsMethodCalculate.markEndTimeMs("removeQRCodeTip", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp");
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageQRCodeBtnComp$DownloadSmallFileTaskCallBack");
    }
}
