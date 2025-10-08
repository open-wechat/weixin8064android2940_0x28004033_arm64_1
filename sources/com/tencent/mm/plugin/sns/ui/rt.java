package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class rt implements tw4.j5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160483d;

    public rt(SnsUIAction snsUIAction) {
        this.f160483d = snsUIAction;
    }

    @Override // tw4.j5
    public boolean x5() {
        SnsMethodCalculate.markStartTimeMs("isAtBottom", "com.tencent.mm.plugin.sns.ui.SnsUIAction$4");
        boolean zN = this.f160483d.n();
        SnsMethodCalculate.markEndTimeMs("isAtBottom", "com.tencent.mm.plugin.sns.ui.SnsUIAction$4");
        return zN;
    }
}
