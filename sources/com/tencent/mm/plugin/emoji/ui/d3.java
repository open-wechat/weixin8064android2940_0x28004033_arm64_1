package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.R;
import tw4.o4;

/* loaded from: classes7.dex */
public class d3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiStoreTopicUI f92527d;

    public d3(EmojiStoreTopicUI emojiStoreTopicUI) {
        this.f92527d = emojiStoreTopicUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        EmojiStoreTopicUI emojiStoreTopicUI = this.f92527d;
        g4Var.g(1001, emojiStoreTopicUI.getString(R.string.by5), R.raw.bottomsheet_icon_transmit);
        g4Var.g(1000, emojiStoreTopicUI.getString(R.string.by6), R.raw.bottomsheet_icon_moment);
    }
}
