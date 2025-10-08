package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class fe implements e3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsBaseGalleryUI f158566a;

    public fe(SnsBaseGalleryUI snsBaseGalleryUI) {
        this.f158566a = snsBaseGalleryUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.e3
    public void a(List list) {
        SnsMethodCalculate.markStartTimeMs("onMenuShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$1");
        if (list != null && list.contains(1011)) {
            SnsBaseGalleryUI snsBaseGalleryUI = this.f158566a;
            ym3.d dVarK6 = SnsBaseGalleryUI.K6(snsBaseGalleryUI);
            int iV6 = snsBaseGalleryUI.V6();
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            int i16 = snsBaseGalleryUI.f157065t;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
            ((qn3.o) dVarK6).a(2, iV6, i16);
        }
        SnsMethodCalculate.markEndTimeMs("onMenuShow", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.e3
    public void b() {
        SnsMethodCalculate.markStartTimeMs("onMenuDismiss", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$1");
        ((qn3.o) SnsBaseGalleryUI.K6(this.f158566a)).f338257a.clear();
        SnsMethodCalculate.markEndTimeMs("onMenuDismiss", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$1");
    }
}
