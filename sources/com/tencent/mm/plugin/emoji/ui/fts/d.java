package com.tencent.mm.plugin.emoji.ui.fts;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSEmojiDetailPageUI f92584d;

    public d(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92584d = fTSEmojiDetailPageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f92584d.finish();
        return false;
    }
}
