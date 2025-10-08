package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class k2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiPaidUI f92638d;

    public k2(EmojiPaidUI emojiPaidUI) {
        this.f92638d = emojiPaidUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = EmojiPaidUI.L;
        EmojiPaidUI emojiPaidUI = this.f92638d;
        tw4.e1.h(emojiPaidUI.getContext(), null, null, emojiPaidUI.getResources().getString(R.string.bxo), false, new l2(emojiPaidUI));
        return true;
    }
}
