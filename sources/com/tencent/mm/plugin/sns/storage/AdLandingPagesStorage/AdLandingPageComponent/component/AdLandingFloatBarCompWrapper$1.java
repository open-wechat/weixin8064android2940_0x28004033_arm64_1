package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.autogen.events.SnsAdShowFloatCompEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.fv;

/* loaded from: classes4.dex */
class AdLandingFloatBarCompWrapper$1 extends IListener<SnsAdShowFloatCompEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f155295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLandingFloatBarCompWrapper$1(y yVar, androidx.lifecycle.y yVar2) {
        super(yVar2);
        this.f155295d = yVar;
        this.__eventId = 1394784535;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1");
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1");
        fv fvVar = ((SnsAdShowFloatCompEvent) iEvent).f52139g;
        boolean z16 = false;
        if (fvVar != null) {
            int i16 = fvVar.f212865a;
            Context context = fvVar.f212866b;
            y yVar = this.f155295d;
            if (context != yVar.f156108s) {
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1");
            } else {
                if (i16 == 0 && !y.L(yVar)) {
                    y yVar2 = this.f155295d;
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                    boolean z17 = yVar2.E;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                    if (z17) {
                        this.f155295d.c0();
                    } else {
                        this.f155295d.S(true);
                    }
                    y yVar3 = this.f155295d;
                    SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                    yVar3.I = true;
                    SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                } else if (i16 == 1 && y.L(this.f155295d)) {
                    y yVar4 = this.f155295d;
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                    boolean z18 = yVar4.E;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                    if (z18) {
                        y yVar5 = this.f155295d;
                        if (yVar5.K != null && yVar5.L != null) {
                            y.N(yVar5, false);
                            this.f155295d.L.end();
                            this.f155295d.K.end();
                        }
                    }
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    l lVar = new l(this);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(lVar, 100L, false);
                    y yVar6 = this.f155295d;
                    SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                    yVar6.I = false;
                    SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper");
                }
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1");
                z16 = true;
            }
        } else {
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1");
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFloatBarCompWrapper$1");
        return z16;
    }
}
