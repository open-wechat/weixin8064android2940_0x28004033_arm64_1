package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public final class c2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiMineListFragment f92520d;

    public c2(EmojiMineListFragment emojiMineListFragment) {
        this.f92520d = emojiMineListFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f92520d.finish();
        return true;
    }
}
