package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class tj implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsMsgUI f160653d;

    public tj(SnsMsgUI snsMsgUI) {
        this.f160653d = snsMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$3");
        SnsMsgUI snsMsgUI = this.f160653d;
        tw4.e1.t(snsMsgUI.getContext(), snsMsgUI.getString(R.string.jcq), "", new sj(this), null);
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$3");
        return true;
    }
}
