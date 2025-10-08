package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class kk implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsMsgUIWithAll f159664d;

    public kk(SnsMsgUIWithAll snsMsgUIWithAll) {
        this.f159664d = snsMsgUIWithAll;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithAll$1");
        SnsMsgUIWithAll snsMsgUIWithAll = this.f159664d;
        if (snsMsgUIWithAll.C && com.tencent.mm.plugin.sns.model.l4.Qb().r1() > 0) {
            com.tencent.mm.plugin.sns.model.l4.Qb().X1();
        }
        boolean z16 = snsMsgUIWithAll.f157514x0;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithAll");
        snsMsgUIWithAll.l7(-1, z16);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithAll");
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUIWithAll$1");
        return true;
    }
}
