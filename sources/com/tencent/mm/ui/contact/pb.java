package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class pb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectConversationMemberUI f194158d;

    public pb(SnsSelectConversationMemberUI snsSelectConversationMemberUI) {
        this.f194158d = snsSelectConversationMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsSelectConversationMemberUI snsSelectConversationMemberUI = this.f194158d;
        if (snsSelectConversationMemberUI.n7(snsSelectConversationMemberUI.G.size())) {
            return false;
        }
        Intent intent = new Intent();
        if (com.tencent.mm.sdk.platformtools.x8.L0(snsSelectConversationMemberUI.G)) {
            intent.putExtra("Select_Conv_User", "");
        } else {
            intent.putExtra("Select_Conv_User", com.tencent.mm.sdk.platformtools.x8.c1(snsSelectConversationMemberUI.G, ","));
        }
        snsSelectConversationMemberUI.getClass();
        snsSelectConversationMemberUI.setResult(-1, intent);
        snsSelectConversationMemberUI.finish();
        com.tencent.mm.sdk.platformtools.x3.i(new ob(this), 100L);
        snsSelectConversationMemberUI.hideVKB();
        return true;
    }
}
