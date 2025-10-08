package com.tencent.mm.plugin.sns.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mb extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f159918a;

    public mb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f159918a = snsAdNativeLandingPagesUI;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onReceive", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$1");
        int iG = com.tencent.mm.sdk.platformtools.c2.g(intent, "show", 0);
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f159918a;
        if (SnsAdNativeLandingPagesUI.K6(snsAdNativeLandingPagesUI) == null || !(SnsAdNativeLandingPagesUI.K6(snsAdNativeLandingPagesUI).getAdapter() instanceof androidx.fragment.app.y1)) {
            com.tencent.mm.sdk.platformtools.m2.s(snsAdNativeLandingPagesUI.f156961e, "videoProgressbarStatusChangeReceiver called ,but the viewpager or adapter is null!!", null);
            SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$1");
            return;
        }
        androidx.fragment.app.y1 y1Var = (androidx.fragment.app.y1) SnsAdNativeLandingPagesUI.K6(snsAdNativeLandingPagesUI).getAdapter();
        int currentItem = SnsAdNativeLandingPagesUI.K6(snsAdNativeLandingPagesUI).getCurrentItem();
        if (currentItem >= y1Var.getCount()) {
            com.tencent.mm.sdk.platformtools.m2.s(snsAdNativeLandingPagesUI.f156961e, "videoProgressbarStatusChangeReceiver called ,current index is larger than item count!!!", null);
            SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$1");
            return;
        }
        String str = snsAdNativeLandingPagesUI.f156961e;
        ContentFragment contentFragment = (ContentFragment) y1Var.getItem(currentItem);
        boolean z16 = iG == 1;
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.W1 = z16;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        snsAdNativeLandingPagesUI.m8(500L);
        contentFragment.getClass();
        SnsMethodCalculate.markStartTimeMs("videoCompProgressBarStatusChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        contentFragment.f156021t = z16;
        if (!contentFragment.T() || z16) {
            contentFragment.f0();
        } else {
            contentFragment.e0();
        }
        SnsMethodCalculate.markEndTimeMs("videoCompProgressBarStatusChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
        SnsMethodCalculate.markEndTimeMs("onReceive", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$1");
    }
}
