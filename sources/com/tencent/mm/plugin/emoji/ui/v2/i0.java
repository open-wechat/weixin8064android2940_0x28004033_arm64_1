package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.MenuItem;
import com.tencent.mm.plugin.websearch.r1;
import com.tencent.mm.sdk.platformtools.a3;
import mh4.b1;

/* loaded from: classes.dex */
public class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2UI f92853d;

    public i0(EmojiStoreV2UI emojiStoreV2UI) {
        this.f92853d = emojiStoreV2UI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = EmojiStoreV2UI.f92818s;
        EmojiStoreV2UI emojiStoreV2UI = this.f92853d;
        emojiStoreV2UI.getClass();
        ((r1) ((b1) bv4.n0.c(b1.class))).fa(a3.f181960a, new k0(emojiStoreV2UI));
        return false;
    }
}
