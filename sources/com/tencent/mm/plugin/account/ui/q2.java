package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class q2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ InviteRecommendChoiceUI f69771d;

    public q2(InviteRecommendChoiceUI inviteRecommendChoiceUI) {
        this.f69771d = inviteRecommendChoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        InviteRecommendChoiceUI inviteRecommendChoiceUI = this.f69771d;
        inviteRecommendChoiceUI.hideVKB();
        inviteRecommendChoiceUI.finish();
        return true;
    }
}
