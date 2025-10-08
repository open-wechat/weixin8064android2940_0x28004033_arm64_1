package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes7.dex */
public class cp implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsTagDetailUI f158323d;

    public cp(SnsTagDetailUI snsTagDetailUI) {
        this.f158323d = snsTagDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$5");
        StringBuilder sb6 = new StringBuilder();
        SnsTagDetailUI snsTagDetailUI = this.f158323d;
        sb6.append(snsTagDetailUI.f157661m);
        sb6.append(" ");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.c1(snsTagDetailUI.f157659h, ","));
        if (!sb6.toString().equals(snsTagDetailUI.f157662n) || snsTagDetailUI.f157660i == 0) {
            tw4.e1.n(snsTagDetailUI, R.string.jff, R.string.yv, new bp(this), null);
            SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$5");
            return true;
        }
        snsTagDetailUI.finish();
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsTagDetailUI$5");
        return true;
    }
}
