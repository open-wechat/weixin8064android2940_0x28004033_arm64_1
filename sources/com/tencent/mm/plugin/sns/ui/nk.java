package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class nk implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsMsgUIWithRelevance f160032d;

    public nk(SnsMsgUIWithRelevance snsMsgUIWithRelevance) {
        this.f160032d = snsMsgUIWithRelevance;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$1");
        if (com.tencent.mm.plugin.sns.model.l4.Qb().v1() > 0) {
            com.tencent.mm.plugin.sns.model.l4.Qb().X1();
        }
        Intent intent = new Intent();
        SnsMsgUIWithRelevance snsMsgUIWithRelevance = this.f160032d;
        intent.putExtra("sns_cmd_list", snsMsgUIWithRelevance.f157507u);
        snsMsgUIWithRelevance.setResult(-1, intent);
        snsMsgUIWithRelevance.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithRelevance$1");
        return true;
    }
}
