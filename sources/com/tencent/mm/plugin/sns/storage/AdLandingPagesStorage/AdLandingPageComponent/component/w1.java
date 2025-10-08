package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class w1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ z1 f155860d;

    public w1(z1 z1Var) {
        this.f155860d = z1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$3");
        z1 z1Var = this.f155860d;
        if (menuItem != null) {
            try {
                if (menuItem.getItemId() == 1) {
                    String strO = z1Var.s().o();
                    long j16 = z1Var.B.f340873s1.f374827a;
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
                    z1Var.j0(strO, j16, 1);
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp");
                    z1.e0(z1Var);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("ADAppointment.AdLandingPageAppointmentBtnComp", "onMMMenuItemSelected exp=" + th6.toString(), null);
            }
        }
        Context context = z1Var.f155306d;
        if (context instanceof SnsAdNativeLandingPagesUI) {
            ka.f((SnsAdNativeLandingPagesUI) context);
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$3");
    }
}
