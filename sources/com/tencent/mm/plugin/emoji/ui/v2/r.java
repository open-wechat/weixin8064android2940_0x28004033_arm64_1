package com.tencent.mm.plugin.emoji.ui.v2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes7.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92881d;

    public r(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92881d = emojiStoreV2SingleProductUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = EmojiStoreV2SingleProductUI.V;
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92881d;
        emojiStoreV2SingleProductUI.getClass();
        i1 i1Var = new i1((Context) emojiStoreV2SingleProductUI.getContext(), 1, false);
        i1Var.f198461i = new t(emojiStoreV2SingleProductUI);
        i1Var.f198469q = new u(emojiStoreV2SingleProductUI);
        i1Var.u();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 2, 0, "", Integer.valueOf(emojiStoreV2SingleProductUI.f92775m));
        return true;
    }
}
