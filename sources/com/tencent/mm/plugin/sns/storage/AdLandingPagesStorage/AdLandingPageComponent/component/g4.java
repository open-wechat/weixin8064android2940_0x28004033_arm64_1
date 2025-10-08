package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n4 f155471d;

    public g4(n4 n4Var) {
        this.f155471d = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n4 n4Var = this.f155471d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$1");
        try {
            s4 s4Var = n4Var.f155639e;
            s4 s4Var2 = n4Var.f155639e;
            u4 u4Var = s4Var.f155749r;
            SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            t4 t4Var = u4Var.I;
            SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
            if (t4Var == null) {
                u4 u4Var2 = s4Var2.f155749r;
                t4 t4Var2 = new t4(s4Var2.f155749r, null);
                SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                u4Var2.I = t4Var2;
                SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addDataScheme("package");
                u4 u4Var3 = s4Var2.f155749r;
                Context context = u4Var3.f155306d;
                SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                t4 t4Var3 = u4Var3.I;
                SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp");
                context.registerReceiver(t4Var3, intentFilter);
                com.tencent.mm.sdk.platformtools.m2.j("LogStateTransitionState", "ToDownloadState, registerReceiver", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("LogStateTransitionState", "register package receiver failed, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageDownloadApkBtnComp$BtnStateMachine$ToDownloadState$1");
    }
}
