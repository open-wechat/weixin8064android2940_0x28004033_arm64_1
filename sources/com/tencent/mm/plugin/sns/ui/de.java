package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class de implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ee f158372d;

    public de(ee eeVar) {
        this.f158372d = eeVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$13$1");
        if (rg0.j1.d().o() != 6 && rg0.j1.d().o() != 4) {
            ee eeVar = this.f158372d;
            SnsBaseGalleryUI snsBaseGalleryUI = eeVar.f158474d;
            int i16 = SnsBaseGalleryUI.R;
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            int i17 = snsBaseGalleryUI.f157063r;
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            if (i17 == 1) {
                SnsBaseGalleryUI snsBaseGalleryUI2 = eeVar.f158474d;
                tw4.e1.r(snsBaseGalleryUI2, snsBaseGalleryUI2.getString(R.string.f46471wu), "");
                eeVar.f158474d.e5();
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$13$1");
    }
}
