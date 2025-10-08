package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class uj implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUI f160702d;

    public uj(SnsMsgUI snsMsgUI) {
        this.f160702d = snsMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$4");
        SnsMsgUI snsMsgUI = this.f160702d;
        if (snsMsgUI.C && com.tencent.mm.plugin.sns.model.l4.Qb().r1() > 0) {
            com.tencent.mm.plugin.sns.model.l4.Qb().X1();
        }
        Intent intent = new Intent();
        intent.putExtra("sns_cmd_list", snsMsgUI.f157507u);
        snsMsgUI.setResult(-1, intent);
        snsMsgUI.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$4");
        return true;
    }
}
