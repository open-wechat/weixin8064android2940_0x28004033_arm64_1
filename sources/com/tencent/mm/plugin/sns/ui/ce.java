package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanTranslationResultEvent;
import com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.nu2;

/* loaded from: classes4.dex */
public class ce implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanTranslationResultEvent f158304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsBaseGalleryUI.AnonymousClass12 f158305e;

    public ce(SnsBaseGalleryUI.AnonymousClass12 anonymousClass12, ScanTranslationResultEvent scanTranslationResultEvent) {
        this.f158305e = anonymousClass12;
        this.f158304d = scanTranslationResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12$1");
        SnsBaseGalleryUI.AnonymousClass12 anonymousClass12 = this.f158305e;
        SnsBaseGalleryUI snsBaseGalleryUI = SnsBaseGalleryUI.this;
        int i16 = SnsBaseGalleryUI.R;
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        int i17 = snsBaseGalleryUI.f157071z;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        ScanTranslationResultEvent scanTranslationResultEvent = this.f158304d;
        if (i17 == scanTranslationResultEvent.f52085g.f212513a) {
            SnsBaseGalleryUI snsBaseGalleryUI2 = SnsBaseGalleryUI.this;
            snsBaseGalleryUI2.e5();
            dl.ct ctVar = scanTranslationResultEvent.f52085g;
            if (ctVar.f212515c) {
                if (com.tencent.mm.vfs.w6.k(ctVar.f212516d)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsBaseGalleryUI", "trans result succ path %s", ctVar.f212516d);
                    SnsInfoFlip snsInfoFlip = snsBaseGalleryUI2.f157061p;
                    if (snsInfoFlip != null) {
                        nu2 currentFlipItem = snsInfoFlip.getCurrentFlipItem();
                        if (currentFlipItem != null) {
                            currentFlipItem.f406020h = true;
                            currentFlipItem.f406021i = ctVar.f212516d;
                            if (snsBaseGalleryUI2.f157061p.getGallery() != null && snsBaseGalleryUI2.f157061p.getGallery().getAdapter() != null) {
                                snsBaseGalleryUI2.f157061p.getGallery().getAdapter().notifyDataSetChanged();
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsBaseGalleryUI", "ScanTranslationResultEvent current item is null", null);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12$1");
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsBaseGalleryUI", "trans result path %s not exist!", ctVar.f212516d);
            }
            snsBaseGalleryUI2.getClass();
            SnsMethodCalculate.markStartTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            snsBaseGalleryUI2.f157071z = 0;
            SnsMethodCalculate.markEndTimeMs("resetTranslateResult", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            tw4.e1.F(snsBaseGalleryUI2, snsBaseGalleryUI2.getString(R.string.iaw), "", false, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$12$1");
    }
}
