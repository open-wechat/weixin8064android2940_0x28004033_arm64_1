package com.tencent.mm.ui.bizchat;

import android.view.MenuItem;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;

/* loaded from: classes7.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatConversationUI.BizChatConversationFmUI f186364d;

    public a(BizChatConversationUI.BizChatConversationFmUI bizChatConversationFmUI) {
        this.f186364d = bizChatConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f186364d.finish();
        return true;
    }
}
