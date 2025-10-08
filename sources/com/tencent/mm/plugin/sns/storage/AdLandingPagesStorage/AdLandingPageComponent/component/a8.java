package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class a8 extends z2 implements Serializable {
    public final nx3.s B;
    public final com.tencent.mm.plugin.sns.model.t C;

    public a8(Context context, nx3.s sVar, ViewGroup viewGroup) {
        super(context, sVar, viewGroup);
        this.C = new z7(this);
        this.B = sVar;
        nx3.n0 n0VarS = s();
        sVar.f315221u1 = com.tencent.mm.sdk.platformtools.x8.E1(n0VarS.c());
        String strO = n0VarS.o();
        sVar.f315223w1 = strO == null ? "" : strO;
        String strM = n0VarS.m();
        sVar.f315222v1 = strM == null ? "" : strM;
        String strI = n0VarS.i();
        sVar.f315224x1 = strI != null ? strI : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageSmartPhoneBtnComp", "btnInfo=" + sVar, null);
        this.f155650t.a("smartphoneID", (long) sVar.f315219s1);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void W() {
        SnsMethodCalculate.markStartTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSmartPhoneBtnComp");
        AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
        nx3.s sVar = this.B;
        adLandingPagesProxy.doGetSmartPhoneScene(sVar.f315221u1, sVar.f315220t1, sVar.f315222v1, sVar.f315223w1, sVar.f315219s1, sVar.f315224x1, this.C);
        N();
        SnsMethodCalculate.markEndTimeMs("onBtnClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSmartPhoneBtnComp");
    }
}
