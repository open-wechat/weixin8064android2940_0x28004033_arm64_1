package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class t8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SightUploadUI f160639d;

    public t8(SightUploadUI sightUploadUI) {
        this.f160639d = sightUploadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5");
        SightUploadUI sightUploadUI = this.f160639d;
        if (sightUploadUI.isFinishing()) {
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5");
            return false;
        }
        String string = SightUploadUI.K6(sightUploadUI).getText().toString();
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        sightUploadUI.f156898h = string;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SightUploadUI");
        int pasterLen = SightUploadUI.K6(sightUploadUI).getPasterLen();
        a45.f fVarB = a45.f.b(SightUploadUI.K6(sightUploadUI));
        int iM = ho.c.m();
        fVarB.f1004f = 0;
        fVarB.f1003e = iM;
        fVarB.f999a = true;
        fVarB.d(new s8(this, pasterLen));
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$5");
        return false;
    }
}
