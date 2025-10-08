package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class g2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiMineUI f92600d;

    public g2(EmojiMineUI emojiMineUI) {
        this.f92600d = emojiMineUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f92600d.finish();
        return true;
    }
}
