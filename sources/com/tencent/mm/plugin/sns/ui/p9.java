package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p9 implements pp2.g5 {

    /* renamed from: a */
    public final /* synthetic */ oa f160185a;

    public p9(oa oaVar) {
        this.f160185a = oaVar;
    }

    @Override // pp2.g5
    public void a(pp2.ua uaVar) {
        SnsMethodCalculate.markStartTimeMs("onDone", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$10");
        com.tencent.mm.sdk.platformtools.x3.h(new o9(this, uaVar));
        SnsMethodCalculate.markEndTimeMs("onDone", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$10");
    }
}
