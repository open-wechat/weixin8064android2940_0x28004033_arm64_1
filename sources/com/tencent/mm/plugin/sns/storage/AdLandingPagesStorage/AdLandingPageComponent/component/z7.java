package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.app.Activity;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.h83;

/* loaded from: classes4.dex */
public class z7 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a8 f156148a;

    public z7(a8 a8Var) {
        this.f156148a = a8Var;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSmartPhoneBtnComp$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSmartPhoneBtnComp$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSmartPhoneBtnComp$1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageSmartPhoneBtnComp", "onCallback, errType=" + i16 + ", errNo=" + i17, null);
        if (i16 == 0 && i17 == 0) {
            h83 h83Var = new h83();
            try {
                h83Var.parseFrom((byte[]) obj);
                String str = h83Var.f400610d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageSmartPhoneBtnComp", "full_number=" + str + ", dial_id=" + h83Var.f400611e, null);
                AdLandingPagesProxy.getInstance().confirmDialPhoneNum((Activity) this.f156148a.f155306d, str);
            } catch (Exception e16) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdLandingPageSmartPhoneBtnComp", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
            }
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new y7(this));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSmartPhoneBtnComp$1");
    }
}
