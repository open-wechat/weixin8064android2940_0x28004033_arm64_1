package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class lb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectConversationAddressUI f194072d;

    public lb(SnsSelectConversationAddressUI snsSelectConversationAddressUI) {
        this.f194072d = snsSelectConversationAddressUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsSelectConversationAddressUI snsSelectConversationAddressUI = this.f194072d;
        snsSelectConversationAddressUI.finish();
        if (!snsSelectConversationAddressUI.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            snsSelectConversationAddressUI.moveTaskToBack(true);
        }
        return true;
    }
}
