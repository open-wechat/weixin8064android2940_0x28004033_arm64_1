package com.tencent.mm.plugin.emoji.ui.v2;

import com.tencent.mm.R;
import com.tencent.mm.ui.contact.LabelContainerView;
import com.tencent.mm.ui.contact.l4;

/* loaded from: classes10.dex */
public class b0 implements l4 {

    /* renamed from: a */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92840a;

    public b0(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92840a = emojiStoreV2SingleProductUI;
    }

    @Override // com.tencent.mm.ui.contact.l4
    public void a() {
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92840a;
        LabelContainerView labelContainerView = emojiStoreV2SingleProductUI.f92769J;
        if (labelContainerView != null) {
            labelContainerView.clearFocus();
        }
        emojiStoreV2SingleProductUI.f92769J.requestFocus();
        emojiStoreV2SingleProductUI.f92769J.setVisibility(8);
        emojiStoreV2SingleProductUI.showOptionMenu(1001, emojiStoreV2SingleProductUI.C);
        emojiStoreV2SingleProductUI.setMMTitle(R.string.bz4);
    }

    @Override // com.tencent.mm.ui.contact.l4
    public void b() {
        this.f92840a.hideVKB();
    }
}
