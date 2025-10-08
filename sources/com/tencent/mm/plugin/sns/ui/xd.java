package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class xd implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f161639d;

    public xd(SnsAdStreamVideoPlayUI snsAdStreamVideoPlayUI, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f161639d = i1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$4");
        this.f161639d.u();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsAdStreamVideoPlayUI$4");
        return true;
    }
}
