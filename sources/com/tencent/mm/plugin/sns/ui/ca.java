package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class ca implements nr3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oa f158300a;

    public ca(oa oaVar) {
        this.f158300a = oaVar;
    }

    @Override // nr3.a
    public void a(long j16, int i16, boolean z16, String str) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$9");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
            this.f158300a.C(str);
            SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl");
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$9");
    }
}
