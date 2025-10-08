package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public class t implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92892d;

    public t(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92892d = emojiStoreV2SingleProductUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92892d;
        g4Var.g(1001, emojiStoreV2SingleProductUI.getString(R.string.by5), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1000, emojiStoreV2SingleProductUI.getString(R.string.by6), R.raw.bottomsheet_icon_moment);
    }
}
