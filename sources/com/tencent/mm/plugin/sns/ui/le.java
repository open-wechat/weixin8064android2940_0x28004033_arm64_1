package com.tencent.mm.plugin.sns.ui;

import android.view.MotionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class le implements tw4.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsBaseGalleryUI f159733a;

    public le(SnsBaseGalleryUI snsBaseGalleryUI) {
        this.f159733a = snsBaseGalleryUI;
    }

    @Override // tw4.y7
    public boolean a(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onDoubleClick", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$6");
        int i16 = SnsBaseGalleryUI.R;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        SnsBaseGalleryUI snsBaseGalleryUI = this.f159733a;
        ym3.c cVar = snsBaseGalleryUI.f157052J;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        if (cVar == null) {
            SnsMethodCalculate.markEndTimeMs("onDoubleClick", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$6");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        ym3.c cVar2 = snsBaseGalleryUI.f157052J;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI");
        boolean zE = ((qn3.l) cVar2).e(motionEvent);
        SnsMethodCalculate.markEndTimeMs("onDoubleClick", "com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI$6");
        return zE;
    }
}
