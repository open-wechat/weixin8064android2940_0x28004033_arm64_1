package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class et implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ SnsTransparentUI f158491d;

    public et(SnsTransparentUI snsTransparentUI) {
        this.f158491d = snsTransparentUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$2");
        SnsTransparentUI snsTransparentUI = this.f158491d;
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka.e(snsTransparentUI);
        snsTransparentUI.finish();
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$2");
    }
}
