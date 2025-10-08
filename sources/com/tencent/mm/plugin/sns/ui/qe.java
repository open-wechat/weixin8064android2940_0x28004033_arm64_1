package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class qe implements com.tencent.mm.pluginsdk.model.m3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsBrowseUI f160370d;

    public qe(SnsBrowseUI snsBrowseUI) {
        this.f160370d = snsBrowseUI;
    }

    @Override // com.tencent.mm.pluginsdk.model.m3
    public void a(String str) {
        SnsMethodCalculate.markStartTimeMs("onScreenshotTaken", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$1");
        int i16 = SnsBrowseUI.J1;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsBrowseUI snsBrowseUI = this.f160370d;
        String str2 = snsBrowseUI.S;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (str2.equals("")) {
            SnsMethodCalculate.markEndTimeMs("onScreenshotTaken", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$1");
            return;
        }
        uw3.b.a(44);
        com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        String str3 = snsBrowseUI.S;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        vw3.a.a(4, a2VarIc.J1(str3));
        SnsMethodCalculate.markEndTimeMs("onScreenshotTaken", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI$1");
    }
}
