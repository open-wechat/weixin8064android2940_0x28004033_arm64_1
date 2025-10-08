package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes9.dex */
public final class wv implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsWeappView f161600a;

    public wv(SnsWeappView snsWeappView) {
        this.f161600a = snsWeappView;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        SnsMethodCalculate.markStartTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.ui.SnsWeappView$setWeappUsername$1");
        SnsWeappView snsWeappView = this.f161600a;
        if (b5Var == null) {
            int i16 = SnsWeappView.f157894g;
            SnsMethodCalculate.markStartTimeMs("access$setDefaultName", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
            snsWeappView.b();
            SnsMethodCalculate.markEndTimeMs("access$setDefaultName", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
        } else {
            String str = b5Var.field_username;
            int i17 = SnsWeappView.f157894g;
            SnsMethodCalculate.markStartTimeMs("access$getWeappUsername$p", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
            String str2 = snsWeappView.f157897f;
            SnsMethodCalculate.markEndTimeMs("access$getWeappUsername$p", "com.tencent.mm.plugin.sns.ui.SnsWeappView");
            if (!kotlin.jvm.internal.o.b(str, str2)) {
                SnsMethodCalculate.markEndTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.ui.SnsWeappView$setWeappUsername$1");
                return;
            }
            SnsWeappView.a(snsWeappView, b5Var);
        }
        SnsMethodCalculate.markEndTimeMs("onGetWeAppInfo", "com.tencent.mm.plugin.sns.ui.SnsWeappView$setWeappUsername$1");
    }
}
