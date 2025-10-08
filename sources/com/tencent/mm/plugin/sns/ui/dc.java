package com.tencent.mm.plugin.sns.ui;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class dc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158370d;

    public dc(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f158370d = snsAdNativeLandingPagesUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.e0 e0Var;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$31");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158370d;
        if (snsAdNativeLandingPagesUI.keyboardState() != 1) {
            snsAdNativeLandingPagesUI.e8();
        }
        List list = SnsAdNativeLandingPagesUI.f156951k3;
        SnsMethodCalculate.markStartTimeMs("access$6800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        boolean z16 = snsAdNativeLandingPagesUI.R1;
        SnsMethodCalculate.markEndTimeMs("access$6800", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        if (!z16) {
            new ArrayList();
            tx3.r rVar = (tx3.r) SnsAdNativeLandingPagesUI.K6(snsAdNativeLandingPagesUI).getAdapter();
            rVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAllFragment", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
            SnsMethodCalculate.markEndTimeMs("getAllFragment", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragmentAdapter");
            Iterator it = rVar.f368037i.iterator();
            while (it.hasNext()) {
                ContentFragment contentFragment = (ContentFragment) ((Fragment) it.next());
                snsAdNativeLandingPagesUI.keyboardState();
                contentFragment.getClass();
                SnsMethodCalculate.markStartTimeMs("onKeyboardStatusChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
                if (contentFragment.f156012h && (e0Var = contentFragment.f156010f) != null) {
                    e0Var.e();
                }
                SnsMethodCalculate.markEndTimeMs("onKeyboardStatusChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.verticalviewpager.adapter.ContentFragment");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$31");
    }
}
