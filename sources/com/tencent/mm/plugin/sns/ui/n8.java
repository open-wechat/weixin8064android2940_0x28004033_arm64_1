package com.tencent.mm.plugin.sns.ui;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f160017d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SightUploadUI f160018e;

    public n8(SightUploadUI sightUploadUI, int i16) {
        this.f160018e = sightUploadUI;
        this.f160017d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightUploadUI$1");
        SightUploadUI sightUploadUI = this.f160018e;
        SnsEditText snsEditTextK6 = SightUploadUI.K6(sightUploadUI);
        double d16 = this.f160017d;
        snsEditTextK6.setWidth((int) (0.7d * d16));
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        LinearLayout linearLayout = sightUploadUI.f156897g;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        LinearLayout linearLayout2 = sightUploadUI.f156897g;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams((int) (d16 * 0.3d), linearLayout2.getHeight()));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SightUploadUI$1");
    }
}
