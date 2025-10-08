package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class yb implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f161737a;

    public yb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f161737a = snsAdNativeLandingPagesUI;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onMessageClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$29");
        try {
            AdLandingPagesProxy.getInstance().favEditTag();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f161737a.f156961e, "favorite edittag fail, ex = " + e16.getMessage(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onMessageClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$29");
    }
}
