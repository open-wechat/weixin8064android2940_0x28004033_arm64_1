package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class ra implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsAdLBSAuthManagerUI f160449d;

    public ra(SnsAdLBSAuthManagerUI snsAdLBSAuthManagerUI) {
        this.f160449d = snsAdLBSAuthManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI$onCreate$1");
        kotlin.jvm.internal.o.g(it, "it");
        this.f160449d.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsAdLBSAuthManagerUI$onCreate$1");
        return true;
    }
}
