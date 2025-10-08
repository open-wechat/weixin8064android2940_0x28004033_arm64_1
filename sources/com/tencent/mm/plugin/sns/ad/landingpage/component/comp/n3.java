package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n3 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final js3.c0 B;
    public final uq3.x C;
    public final m3 D;
    public qu3.d E;
    public int F;
    public int G;
    public int H;

    public n3(Context context, js3.c0 c0Var, ViewGroup viewGroup) {
        super(context, c0Var, viewGroup);
        this.F = 0;
        this.B = c0Var;
        uq3.x xVar = c0Var.f283938s1;
        this.C = xVar;
        this.D = new m3(this);
        if (xVar != null) {
            this.f155650t.b("finderExportId", xVar.f375051f);
            this.f155650t.b("finderUsername", xVar.f375046a);
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        uq3.x xVar;
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
        super.H();
        if (this.B == null || (xVar = this.C) == null) {
            SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingQuickAddFinderBtnComp", "viewWillAppear, mLastFollowFlg is " + this.F, null);
        e0(this.F);
        AdLandingPagesProxy.getInstance().getAdFinderContact(xVar.f375046a, this.D);
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        uq3.x xVar;
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
        js3.c0 c0Var = this.B;
        if (c0Var == null || (xVar = this.C) == null) {
            SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
            return;
        }
        if (this.F == 0) {
            if (this.E == null) {
                this.E = new qu3.d(this.f155306d, 1000, null);
            }
            this.f155650t.a("opType", 0L);
            qu3.d dVar = this.E;
            String str = c0Var.F;
            int i16 = this.G;
            int i17 = this.H;
            dVar.getClass();
            SnsMethodCalculate.markStartTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
            dVar.f340270f = xVar;
            dVar.f340282r = str;
            dVar.f340271g = this.D;
            dVar.d(xVar, i16, i17);
            SnsMethodCalculate.markEndTimeMs("showBottomSheet", "com.tencent.mm.plugin.sns.ad.timeline.helper.ActionBtnFollowFinderHelper");
        } else {
            String strO = s().o();
            String strK = s().k();
            this.f155650t.a("opType", 1L);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingQuickAddFinderBtnComp", "doBtnClick, uxInfo = " + strO + ", snsId = " + strK, null);
            AdLandingPagesProxy.getInstance().doJumpToFinderProfileUI(this.f155306d, xVar.f375046a, strO, strK, 5);
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
    }

    public void e0(int i16) {
        uq3.x xVar;
        SnsMethodCalculate.markStartTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
        this.F = i16;
        js3.c0 c0Var = this.B;
        if (c0Var == null || (xVar = this.C) == null) {
            SnsMethodCalculate.markEndTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
            return;
        }
        Button buttonU = U();
        if (buttonU == null) {
            SnsMethodCalculate.markEndTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
            return;
        }
        if (i16 == 0) {
            buttonU.setText(c0Var.F);
        } else {
            buttonU.setText(xVar.f375050e);
        }
        SnsMethodCalculate.markEndTimeMs("updateBtnUI", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingQuickAddFinderBtnComp");
    }
}
