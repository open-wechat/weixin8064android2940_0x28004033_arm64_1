package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class mv extends com.tencent.mm.plugin.sns.ui.widget.x2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f159960a;

    public mv(SnsUserUI snsUserUI) {
        this.f159960a = snsUserUI;
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.x2, com.tencent.mm.plugin.sns.ui.widget.v2
    public void d(boolean z16) {
        SnsMethodCalculate.markStartTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.SnsUserUI$5");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.SnsUserUI$5");
            return;
        }
        SnsUserUI snsUserUI = this.f159960a;
        if (SnsUserUI.T6(snsUserUI).n()) {
            SnsUserUI.T6(snsUserUI).h();
        }
        SnsMethodCalculate.markEndTimeMs(w71.q.NAME, "com.tencent.mm.plugin.sns.ui.SnsUserUI$5");
    }
}
