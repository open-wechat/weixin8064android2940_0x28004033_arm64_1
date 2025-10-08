package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class fr extends com.tencent.mm.ui.ub {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f158588e;

    public fr(SnsTimeLineUI snsTimeLineUI) {
        this.f158588e = snsTimeLineUI;
    }

    @Override // com.tencent.mm.ui.ub
    public boolean b() {
        SnsMethodCalculate.markStartTimeMs("getButtonUnabled", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$43");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onMenuItem take photo btn getButtonUnabled: true ", null);
        SnsMethodCalculate.markEndTimeMs("getButtonUnabled", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$43");
        return true;
    }

    @Override // com.tencent.mm.ui.ub
    public void c(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onRealClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$43");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "onMenuItem take photo btn onRealClick", null);
        SnsTimeLineUI.f7(this.f158588e);
        SnsMethodCalculate.markEndTimeMs("onRealClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$43");
    }
}
