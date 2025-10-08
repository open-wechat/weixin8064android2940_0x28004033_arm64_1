package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f153252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f153253e;

    public x1(String str, g2 g2Var) {
        this.f153252d = str;
        this.f153253e = g2Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$selectCardFromReq$1");
        String str = this.f153252d;
        boolean z16 = str == null || str.length() == 0;
        g2 g2Var = this.f153253e;
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$getDefaultCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            String strX = g2Var.X();
            SnsMethodCalculate.markEndTimeMs("access$getDefaultCardId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            StringBuilder sb6 = new StringBuilder("selectCardFromReq, isSelectedBefore=");
            SnsMethodCalculate.markStartTimeMs("access$getMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            boolean z17 = g2Var.S;
            SnsMethodCalculate.markEndTimeMs("access$getMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            sb6.append(z17);
            sb6.append(", use default cardId=");
            sb6.append(strX);
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", sb6.toString(), null);
            str = strX;
        } else {
            StringBuilder sb7 = new StringBuilder("selectCardFromReq, isSelectedBefore=");
            SnsMethodCalculate.markStartTimeMs("access$getMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            boolean z18 = g2Var.S;
            SnsMethodCalculate.markEndTimeMs("access$getMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            sb7.append(z18);
            sb7.append(", cardId=");
            sb7.append(str);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", sb7.toString(), null);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        boolean z19 = g2Var.S;
        SnsMethodCalculate.markEndTimeMs("access$getMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (!z19) {
            SnsMethodCalculate.markStartTimeMs("access$selectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            boolean zI0 = g2Var.i0(str);
            SnsMethodCalculate.markEndTimeMs("access$selectCard", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            SnsMethodCalculate.markStartTimeMs("access$setMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            g2Var.S = zI0;
            SnsMethodCalculate.markEndTimeMs("access$setMIsSelectCardSucc$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$selectCardFromReq$1");
    }
}
