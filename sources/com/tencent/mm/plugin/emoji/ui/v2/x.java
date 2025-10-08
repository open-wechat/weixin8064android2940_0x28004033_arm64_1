package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.sdk.platformtools.m2;
import tw4.l5;

/* loaded from: classes10.dex */
public class x implements l5 {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92896d;

    public x(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92896d = emojiStoreV2SingleProductUI;
    }

    @Override // tw4.l5
    public boolean A6() {
        m2.j("MicroMsg.emoji.EmojiStoreV2SingleProductUI", "onBottom", null);
        int i16 = EmojiStoreV2SingleProductUI.V;
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92896d;
        if (!emojiStoreV2SingleProductUI.H) {
            emojiStoreV2SingleProductUI.L6(emojiStoreV2SingleProductUI.F);
            emojiStoreV2SingleProductUI.H = true;
            emojiStoreV2SingleProductUI.R.sendEmptyMessageDelayed(1002, 200L);
        }
        return true;
    }
}
