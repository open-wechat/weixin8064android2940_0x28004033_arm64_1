package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class j0 extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92621b;

    public j0(EmojiCustomUI emojiCustomUI) {
        this.f92621b = emojiCustomUI;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        return this.f92621b.f92321g.getItemViewType(i16) == 8 ? 5 : 1;
    }
}
