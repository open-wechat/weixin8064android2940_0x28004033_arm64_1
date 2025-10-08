package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class pl implements com.tencent.mm.ui.tools.i3 {

    /* renamed from: a */
    public final /* synthetic */ SnsOnlineVideoActivity f160227a;

    public pl(SnsOnlineVideoActivity snsOnlineVideoActivity) {
        this.f160227a = snsOnlineVideoActivity;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16");
        int i16 = SnsOnlineVideoActivity.f157536t1;
        SnsMethodCalculate.markStartTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsOnlineVideoActivity snsOnlineVideoActivity = this.f160227a;
        snsOnlineVideoActivity.f157549p1 = false;
        SnsMethodCalculate.markEndTimeMs("access$1902", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        snsOnlineVideoActivity.a7(2);
        SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
        new com.tencent.mm.sdk.platformtools.q3().post(new ol(this));
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16");
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16");
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity$16");
    }
}
