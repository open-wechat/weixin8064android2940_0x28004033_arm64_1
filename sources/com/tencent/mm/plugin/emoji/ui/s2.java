package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class s2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiSortFragment f92693d;

    public s2(EmojiSortFragment emojiSortFragment) {
        this.f92693d = emojiSortFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EmojiSortFragment emojiSortFragment = this.f92693d;
        if (emojiSortFragment.getActivity() != null) {
            Intent intent = new Intent();
            intent.putExtra("sortRet", -1);
            emojiSortFragment.getActivity().setResult(0, intent);
        }
        emojiSortFragment.finish();
        return true;
    }
}
