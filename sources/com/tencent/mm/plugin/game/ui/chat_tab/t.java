package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatTabUI2 f132872d;

    public t(GameChatTabUI2 gameChatTabUI2) {
        this.f132872d = gameChatTabUI2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f132872d.finish();
        return false;
    }
}
