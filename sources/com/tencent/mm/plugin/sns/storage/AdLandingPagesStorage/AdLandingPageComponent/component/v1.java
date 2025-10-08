package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class v1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ z1 f155827d;

    public v1(z1 z1Var) {
        this.f155827d = z1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$2");
        z1 z1Var = this.f155827d;
        g4Var.d(1, z1Var.f155306d.getResources().getColor(R.color.a32), z1Var.B.f340873s1.f374834h);
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageAppointmentBtnComp$2");
    }
}
