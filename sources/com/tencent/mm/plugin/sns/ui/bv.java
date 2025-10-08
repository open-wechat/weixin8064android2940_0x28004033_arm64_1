package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class bv implements s35.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f158243d;

    public bv(SnsUserUI snsUserUI) {
        this.f158243d = snsUserUI;
    }

    @Override // s35.k
    public void h6(int i16) {
        SnsMethodCalculate.markStartTimeMs("onStatusBarHeightChange", "com.tencent.mm.plugin.sns.ui.SnsUserUI$16");
        int i17 = SnsUserUI.U;
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsUserUI snsUserUI = this.f158243d;
        View view = snsUserUI.P;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        view.setPadding(0, i16, 0, 0);
        s35.n.e(snsUserUI.getWindow());
        SnsMethodCalculate.markEndTimeMs("onStatusBarHeightChange", "com.tencent.mm.plugin.sns.ui.SnsUserUI$16");
    }
}
