package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class kp implements com.tencent.mm.ui.q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsTagPartlyUI f159670a;

    public kp(SnsTagPartlyUI snsTagPartlyUI) {
        this.f159670a = snsTagPartlyUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPreReset", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$4");
        SnsMethodCalculate.markEndTimeMs("onPreReset", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$4");
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostReset", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$4");
        SnsTagPartlyUI snsTagPartlyUI = this.f159670a;
        snsTagPartlyUI.enableOptionMenu(SnsTagPartlyUI.K6(snsTagPartlyUI).getCount() > 1);
        SnsMethodCalculate.markEndTimeMs("onPostReset", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$4");
    }
}
