package com.tencent.mm.plugin.sns.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class go implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsStarListUI f158649d;

    public go(SnsStarListUI snsStarListUI) {
        this.f158649d = snsStarListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsStarListUI$setStarListUITitle$1");
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        SnsStarListUI activity = this.f158649d;
        kotlin.jvm.internal.o.g(activity, "activity");
        SnsStarListUIC snsStarListUIC = (SnsStarListUIC) d05.z.f207384a.a(activity).a(SnsStarListUIC.class);
        snsStarListUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("getCurrentCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        SnsMethodCalculate.markEndTimeMs("getCurrentCmdList", "com.tencent.mm.plugin.sns.SnsStarListUIC");
        intent.putExtra("sns_cmd_list", snsStarListUIC.f152799q);
        activity.setResult(-1, intent);
        activity.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsStarListUI$setStarListUITitle$1");
        return true;
    }
}
