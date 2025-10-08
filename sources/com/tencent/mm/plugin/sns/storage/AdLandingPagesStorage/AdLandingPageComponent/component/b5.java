package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class b5 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ e5 f155342d;

    /* renamed from: e */
    public final /* synthetic */ RoundedCornerFrameLayout f155343e;

    /* renamed from: f */
    public final /* synthetic */ androidx.lifecycle.i0 f155344f;

    public b5(e5 e5Var, RoundedCornerFrameLayout roundedCornerFrameLayout, androidx.lifecycle.i0 i0Var) {
        this.f155342d = e5Var;
        this.f155343e = roundedCornerFrameLayout;
        this.f155344f = i0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initAnimListener$observer$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initAnimListener$observer$1");
        if (iIntValue == 2) {
            e5 e5Var = this.f155342d;
            e5Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getAnimStarted", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            boolean z16 = e5Var.f155434z;
            SnsMethodCalculate.markEndTimeMs("getAnimStarted", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            if (!z16) {
                g5.a(new WeakReference(this.f155343e));
                androidx.lifecycle.i0 i0Var = this.f155344f;
                i0Var.removeObserver(this);
                SnsMethodCalculate.markStartTimeMs("access$getEnterAnimStatusData$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
                SnsMethodCalculate.markEndTimeMs("access$getEnterAnimStatusData$p", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
                i0Var.removeSource(e5Var.f155433y);
                SnsMethodCalculate.markStartTimeMs("setAnimStarted", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
                e5Var.f155434z = true;
                SnsMethodCalculate.markEndTimeMs("setAnimStarted", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initAnimListener$observer$1");
        SnsMethodCalculate.markEndTimeMs("onChanged", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLinearBtnsLayout$initAnimListener$observer$1");
    }
}
