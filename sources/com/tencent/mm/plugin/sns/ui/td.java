package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes9.dex */
public class td implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsAdProxyUI f160648d;

    public td(SnsAdProxyUI snsAdProxyUI) {
        this.f160648d = snsAdProxyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI$1");
        int i16 = SnsAdProxyUI.f157030f;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        SnsAdProxyUI snsAdProxyUI = this.f160648d;
        boolean z16 = snsAdProxyUI.f157031e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdBlankUI", "finish, after delay", null);
            SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
            snsAdProxyUI.f157031e = false;
            SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI");
            snsAdProxyUI.finish();
            snsAdProxyUI.overridePendingTransition(R.anim.p, R.anim.p);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsAdProxyUI$1");
    }
}
