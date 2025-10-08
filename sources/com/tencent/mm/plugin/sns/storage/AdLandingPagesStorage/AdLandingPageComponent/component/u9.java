package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import wq4.oc3;

/* loaded from: classes4.dex */
public final class u9 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f155814a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f155815b;

    public u9(String str, kotlinx.coroutines.q qVar) {
        this.f155814a = str;
        this.f155815b = qVar;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1$1$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1$1$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1$1$1");
        j9 j9Var = x9.f156101e;
        j9Var.a();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingQRCodeBtnCompDelegate", "onCallback() called with: errType = " + i16 + ", errNo = " + i17 + ", obj = " + obj, null);
        kotlinx.coroutines.q qVar = this.f155815b;
        if (i16 == 0 && i17 == 0) {
            try {
                if (obj instanceof byte[]) {
                    oc3 oc3Var = new oc3();
                    oc3Var.parseFrom((byte[]) obj);
                    if (kotlin.jvm.internal.o.b(this.f155814a, oc3Var.f406446f)) {
                        j9Var.a();
                        com.tencent.mm.sdk.platformtools.m2.j("AdLandingQRCodeBtnCompDelegate", "request new qr image imgUrl completed " + oc3Var.f406444d, null);
                        Result.Companion companion = Result.INSTANCE;
                        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(oc3Var.f406444d));
                        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1$1$1");
                        return;
                    }
                }
            } catch (Throwable th6) {
                x9.f156101e.a();
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingQRCodeBtnCompDelegate", th6.toString(), null);
            }
        }
        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1$1$1");
    }
}
