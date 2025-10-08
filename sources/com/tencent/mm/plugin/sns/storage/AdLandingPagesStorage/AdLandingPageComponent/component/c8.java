package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class c8 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ i8 f155387a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(i8 i8Var, Looper looper) {
        super(looper);
        this.f155387a = i8Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$2");
        i8 i8Var = this.f155387a;
        i8Var.N("com.tencent.mm.adlanding.sphereimage.next_page_view_alpha_none");
        i8Var.B = false;
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent$2");
    }
}
