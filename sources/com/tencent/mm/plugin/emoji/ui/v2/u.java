package com.tencent.mm.plugin.emoji.ui.v2;

import android.view.MenuItem;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import tw4.t4;

/* loaded from: classes7.dex */
public class u implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreV2SingleProductUI f92893d;

    public u(EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI) {
        this.f92893d = emojiStoreV2SingleProductUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        EmojiStoreV2SingleProductUI emojiStoreV2SingleProductUI = this.f92893d;
        if (itemId == 1000) {
            cu1.k.a(emojiStoreV2SingleProductUI.getContext(), emojiStoreV2SingleProductUI.f92776n, emojiStoreV2SingleProductUI.f92778p, emojiStoreV2SingleProductUI.f92777o, ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().S(), EmojiLogic.c(emojiStoreV2SingleProductUI.f92775m, emojiStoreV2SingleProductUI.f92776n, emojiStoreV2SingleProductUI.f92778p, emojiStoreV2SingleProductUI.f92777o, emojiStoreV2SingleProductUI.f92779q, emojiStoreV2SingleProductUI.f92781s, null), 12);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 2, 1, "", Integer.valueOf(emojiStoreV2SingleProductUI.f92775m));
            return;
        }
        if (itemId != 1001) {
            return;
        }
        new nn4.a();
        oz4.a aVar = new oz4.a();
        aVar.o(ds2.v.f215831a.a(emojiStoreV2SingleProductUI.f92776n, emojiStoreV2SingleProductUI.f92778p, emojiStoreV2SingleProductUI.f92775m, emojiStoreV2SingleProductUI.f92777o, emojiStoreV2SingleProductUI.f92779q, emojiStoreV2SingleProductUI.f92781s, null));
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = 5;
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(emojiStoreV2SingleProductUI.getContext(), aVar, rVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 2, 2, "", Integer.valueOf(emojiStoreV2SingleProductUI.f92775m));
    }
}
