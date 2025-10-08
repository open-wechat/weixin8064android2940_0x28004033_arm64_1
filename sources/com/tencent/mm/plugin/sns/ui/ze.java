package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ze implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f161812d;

    public ze(SnsBrowseUI snsBrowseUI) {
        this.f161812d = snsBrowseUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$7");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "onSceneEnd:%s errtype:%s errcode:%s", n1Var, Integer.valueOf(i16), Integer.valueOf(i17));
        if (n1Var instanceof com.tencent.mm.plugin.sns.model.p2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "onSceneEnd from NetSceneSnsObjectDetial", null);
            boolean zL = ((com.tencent.mm.plugin.sns.model.p2) n1Var).L(i16, i17);
            SnsBrowseUI snsBrowseUI = this.f161812d;
            if (zL) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "onSceneEnd: respObject nil, forbidAccess = true", null);
                int i18 = SnsBrowseUI.J1;
                SnsMethodCalculate.markStartTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                snsBrowseUI.A1 = true;
                SnsMethodCalculate.markEndTimeMs("access$1702", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            }
            int i19 = SnsBrowseUI.J1;
            SnsMethodCalculate.markStartTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            snsBrowseUI.C1 = false;
            SnsMethodCalculate.markEndTimeMs("access$802", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            boolean z16 = snsBrowseUI.f157088y1;
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            if (!z16) {
                SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                snsBrowseUI.i7();
                SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$7");
    }
}
