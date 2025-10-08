package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import tw4.t4;

/* loaded from: classes7.dex */
public class e3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreTopicUI f92533d;

    public e3(EmojiStoreTopicUI emojiStoreTopicUI) {
        this.f92533d = emojiStoreTopicUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        EmojiStoreTopicUI emojiStoreTopicUI = this.f92533d;
        if (itemId == 1000) {
            cu1.k.a(emojiStoreTopicUI.getContext(), emojiStoreTopicUI.K, emojiStoreTopicUI.M, emojiStoreTopicUI.L, ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().S(), EmojiLogic.c(emojiStoreTopicUI.f92444J, emojiStoreTopicUI.K, emojiStoreTopicUI.M, emojiStoreTopicUI.L, emojiStoreTopicUI.N, 0, null), 13);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 1, 1, "", Integer.valueOf(emojiStoreTopicUI.f92444J));
            return;
        }
        if (itemId != 1001) {
            return;
        }
        oz4.a aVar = new oz4.a();
        aVar.o(ds2.v.f215831a.a(emojiStoreTopicUI.K, emojiStoreTopicUI.M, emojiStoreTopicUI.f92444J, emojiStoreTopicUI.L, emojiStoreTopicUI.N, 0, ""));
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = 5;
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(emojiStoreTopicUI.getContext(), aVar, rVar);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 1, 2, "", Integer.valueOf(emojiStoreTopicUI.f92444J));
    }
}
