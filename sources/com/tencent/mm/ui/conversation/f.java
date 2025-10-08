package com.tencent.mm.ui.conversation;

import android.view.MenuItem;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;

/* loaded from: classes7.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194768d;

    public f(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194768d = appBrandServiceConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194768d.finish();
        return true;
    }
}
