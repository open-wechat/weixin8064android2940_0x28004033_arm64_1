package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class dq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI.AnonymousClass21 f158422d;

    public dq(SnsTimeLineUI.AnonymousClass21 anonymousClass21) {
        this.f158422d = anonymousClass21;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21$1");
        SnsTimeLineUI.AnonymousClass21 anonymousClass21 = this.f158422d;
        if (SnsTimeLineUI.M6(SnsTimeLineUI.this) != null) {
            SnsTimeLineUI.M6(SnsTimeLineUI.this).a2("");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$21$1");
    }
}
