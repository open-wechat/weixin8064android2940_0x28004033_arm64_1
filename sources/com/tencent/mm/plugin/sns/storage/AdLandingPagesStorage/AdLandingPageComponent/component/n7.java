package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.autogen.events.OpenSnsAdFloatPageEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class n7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p7 f155643d;

    public n7(p7 p7Var) {
        this.f155643d = p7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$3");
        p7 p7Var = this.f155643d;
        if (x7.g0(p7Var.f155675a).P != null) {
            x7 x7Var = p7Var.f155675a;
            if (!x7.Y(x7Var)) {
                int durationMs = x7.c0(x7Var).getDurationMs();
                int i16 = x7.g0(x7Var).P.f315209b;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageSightVideoComponent", "OpenSnsAdFloatPageEvent, onCompletion totalMs=" + durationMs + ", floatStartTime=" + i16 + ", hasShowFloat=" + x7.Y(x7Var), null);
                if (durationMs < i16) {
                    SnsMethodCalculate.markStartTimeMs("access$1002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                    x7Var.Y = true;
                    SnsMethodCalculate.markEndTimeMs("access$1002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent");
                    OpenSnsAdFloatPageEvent openSnsAdFloatPageEvent = new OpenSnsAdFloatPageEvent();
                    openSnsAdFloatPageEvent.f51948g.f214387a = x7.g0(x7Var).P.f315208a;
                    openSnsAdFloatPageEvent.e();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSightVideoComponent$6$3");
    }
}
