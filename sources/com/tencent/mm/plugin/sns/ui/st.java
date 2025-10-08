package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class st implements tw4.k5 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160623d;

    public st(SnsUIAction snsUIAction) {
        this.f160623d = snsUIAction;
    }

    @Override // tw4.k5
    public boolean E0() {
        SnsMethodCalculate.markStartTimeMs("isAtTop", "com.tencent.mm.plugin.sns.ui.SnsUIAction$5");
        boolean zO = this.f160623d.o();
        SnsMethodCalculate.markEndTimeMs("isAtTop", "com.tencent.mm.plugin.sns.ui.SnsUIAction$5");
        return zO;
    }
}
