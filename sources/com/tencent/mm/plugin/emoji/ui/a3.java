package com.tencent.mm.plugin.emoji.ui;

import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EmojiSortUI f92496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(EmojiSortUI emojiSortUI) {
        super(0);
        this.f92496d = emojiSortUI;
    }

    @Override // di5.a
    public Object invoke() {
        EmojiSortUI emojiSortUI = this.f92496d;
        FrameLayout frameLayout = new FrameLayout(emojiSortUI);
        frameLayout.setId(emojiSortUI.f92442e);
        return frameLayout;
    }
}
