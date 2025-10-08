package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class cb implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsAdNativeLandingPagesUI f158301a;

    public cb(SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI) {
        this.f158301a = snsAdNativeLandingPagesUI;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$11");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$11");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$11");
        SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = this.f158301a;
        com.tencent.mm.sdk.platformtools.m2.j(snsAdNativeLandingPagesUI.f156961e, "doUpdateUxInfoScene end, errType=" + i16 + ", errNo=" + i17 + ", newUxInfo=" + obj, null);
        if (i16 == 0 && i17 == 0 && (obj instanceof String)) {
            SnsMethodCalculate.markStartTimeMs("access$3402", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            snsAdNativeLandingPagesUI.X = (String) obj;
            SnsMethodCalculate.markEndTimeMs("access$3402", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI$11");
    }
}
