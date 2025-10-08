package com.tencent.mm.plugin.sns.ui;

import android.view.KeyEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class te implements com.tencent.mm.ui.tools.j3 {

    /* renamed from: a */
    public final /* synthetic */ ue f160649a;

    public te(ue ueVar) {
        this.f160649a = ueVar;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
    }

    @Override // com.tencent.mm.ui.tools.j3
    public void b(float f16) {
        SnsMethodCalculate.markStartTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
        ue ueVar = this.f160649a;
        KeyEvent.Callback currentImageView = ueVar.f160696d.f157061p.getCurrentImageView();
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        boolean z16 = ueVar.f160696d.D1;
        SnsMethodCalculate.markEndTimeMs("access$1000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (z16 && (currentImageView instanceof tw4.f0)) {
            ((tw4.f0) currentImageView).n(f16, true);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationUpdate", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
        ue ueVar = this.f160649a;
        SnsBrowseUI snsBrowseUI = ueVar.f160696d;
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.f157088y1 = false;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsBrowseUI snsBrowseUI2 = ueVar.f160696d;
        boolean z16 = snsBrowseUI2.C1;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (!z16) {
            SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            snsBrowseUI2.i7();
            SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        }
        SnsInfoFlip snsInfoFlip = snsBrowseUI2.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.h0();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
        ue ueVar = this.f160649a;
        SnsBrowseUI snsBrowseUI = ueVar.f160696d;
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        snsBrowseUI.f157088y1 = true;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsBrowseUI snsBrowseUI2 = ueVar.f160696d;
        snsBrowseUI2.getClass();
        SnsMethodCalculate.markStartTimeMs("checkRequestCheckFeedForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (snsBrowseUI2.B1 != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "requestCheckFeedForbidAccess: ", null);
            snsBrowseUI2.C1 = true;
            rg0.j1.n().f345592b.g(new com.tencent.mm.plugin.sns.model.p2(snsBrowseUI2.B1));
        }
        SnsMethodCalculate.markEndTimeMs("checkRequestCheckFeedForbidAccess", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsInfoFlip snsInfoFlip = snsBrowseUI2.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.Q();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$4$1");
    }
}
