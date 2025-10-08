package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2RewardDetailUI f92869d;

    public o(EmojiStoreV2RewardDetailUI emojiStoreV2RewardDetailUI) {
        this.f92869d = emojiStoreV2RewardDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f92869d.finish();
        return false;
    }
}
