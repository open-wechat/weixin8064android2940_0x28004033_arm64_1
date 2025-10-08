package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class qb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectConversationMemberUI f194197d;

    public qb(SnsSelectConversationMemberUI snsSelectConversationMemberUI) {
        this.f194197d = snsSelectConversationMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsSelectConversationMemberUI snsSelectConversationMemberUI = this.f194197d;
        snsSelectConversationMemberUI.finish();
        if (!snsSelectConversationMemberUI.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            snsSelectConversationMemberUI.moveTaskToBack(true);
        }
        return true;
    }
}
