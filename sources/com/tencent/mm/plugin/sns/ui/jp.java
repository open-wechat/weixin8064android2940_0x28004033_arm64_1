package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class jp implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTagPartlyUI f159601d;

    public jp(SnsTagPartlyUI snsTagPartlyUI) {
        this.f159601d = snsTagPartlyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$3");
        SnsTagPartlyUI snsTagPartlyUI = this.f159601d;
        SnsTagPartlyUI.K6(snsTagPartlyUI).f160148p = !SnsTagPartlyUI.K6(snsTagPartlyUI).f160148p;
        snsTagPartlyUI.updateOptionMenuText(0, snsTagPartlyUI.getString(SnsTagPartlyUI.K6(snsTagPartlyUI).f160148p ? R.string.f46412v5 : R.string.jft));
        SnsTagPartlyUI.K6(snsTagPartlyUI).notifyDataSetChanged();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagPartlyUI$3");
        return true;
    }
}
