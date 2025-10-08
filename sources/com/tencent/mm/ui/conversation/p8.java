package com.tencent.mm.ui.conversation;

import android.view.MenuItem;

/* loaded from: classes6.dex */
public class p8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizConversationUI f195088d;

    public p8(NewBizConversationUI newBizConversationUI) {
        this.f195088d = newBizConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f195088d.finish();
        return true;
    }
}
