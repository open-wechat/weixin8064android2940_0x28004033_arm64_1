package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class in implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsSightPlayerUI f159331a;

    public in(SnsSightPlayerUI snsSightPlayerUI) {
        this.f159331a = snsSightPlayerUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12");
        new com.tencent.mm.sdk.platformtools.q3().post(new hn(this));
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12");
        SnsSightPlayerUI snsSightPlayerUI = this.f159331a;
        if (SnsSightPlayerUI.Q6(snsSightPlayerUI) != null) {
            SnsSightPlayerUI.Q6(snsSightPlayerUI).setVisibility(8);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsSightPlayerUI$12");
    }
}
