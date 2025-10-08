package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.LabelContainerView;

/* loaded from: classes10.dex */
public class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92897d;

    public z(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92897d = emojiStoreV2SingleProductUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92897d;
        LabelContainerView labelContainerView = emojiStoreV2SingleProductUI.f92769J;
        if (labelContainerView == null || labelContainerView.getVisibility() != 0) {
            emojiStoreV2SingleProductUI.finish();
            return false;
        }
        emojiStoreV2SingleProductUI.f92769J.setVisibility(8);
        emojiStoreV2SingleProductUI.showOptionMenu(1001, emojiStoreV2SingleProductUI.C);
        emojiStoreV2SingleProductUI.setMMTitle(R.string.bz4);
        return false;
    }
}
