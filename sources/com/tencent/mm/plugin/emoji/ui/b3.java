package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class b3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiStoreTopicUI f92510d;

    public b3(EmojiStoreTopicUI emojiStoreTopicUI) {
        this.f92510d = emojiStoreTopicUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EmojiStoreTopicUI emojiStoreTopicUI = this.f92510d;
        if (x8.K0(emojiStoreTopicUI.K) || x8.K0(emojiStoreTopicUI.L)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiStoreTopicUI", "name or url is null.", null);
        } else {
            emojiStoreTopicUI.getClass();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) emojiStoreTopicUI.getContext(), 1, false);
            i1Var.f198461i = new d3(emojiStoreTopicUI);
            i1Var.f198469q = new e3(emojiStoreTopicUI);
            i1Var.u();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13224, 1, 0, "", Integer.valueOf(emojiStoreTopicUI.f92444J));
        }
        return true;
    }
}
