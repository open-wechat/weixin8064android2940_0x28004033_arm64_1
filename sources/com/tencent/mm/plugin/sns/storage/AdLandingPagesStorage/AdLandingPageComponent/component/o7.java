package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.autogen.events.OpenSnsAdFloatPageEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f155655d;

    /* renamed from: e */
    public final /* synthetic */ p7 f155656e;

    public o7(p7 p7Var, int i16) {
        this.f155656e = p7Var;
        this.f155655d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$4");
        p7 p7Var = this.f155656e;
        x7 x7Var = p7Var.f155675a;
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        int i16 = x7Var.f156098z;
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        x7 x7Var2 = p7Var.f155675a;
        int i17 = this.f155655d;
        x7Var2.p0(i17);
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
        if (x7.g0(x7Var2).P != null && !x7.Y(x7Var2)) {
            int i18 = x7.g0(x7Var2).P.f315209b / 1000;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "OpenSnsAdFloatPageEvent, updateTime seconds=" + i17 + ", floatSeconds=" + i18 + ", hasShowFloat=" + x7.Y(x7Var2), null);
            if (i17 >= i18) {
                SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                x7Var2.Y = true;
                SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                OpenSnsAdFloatPageEvent openSnsAdFloatPageEvent = new OpenSnsAdFloatPageEvent();
                openSnsAdFloatPageEvent.f51948g.f214387a = x7.g0(x7Var2).P.f315208a;
                openSnsAdFloatPageEvent.e();
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$4");
    }
}
