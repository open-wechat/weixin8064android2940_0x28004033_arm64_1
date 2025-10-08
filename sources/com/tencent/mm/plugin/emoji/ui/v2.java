package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class v2 implements q55.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiSortFragment f92715a;

    public v2(EmojiSortFragment emojiSortFragment) {
        this.f92715a = emojiSortFragment;
    }

    @Override // q55.o
    public void a(int i16, int i17) {
        EmojiSortFragment emojiSortFragment = this.f92715a;
        qu1.i iVar = (qu1.i) emojiSortFragment.f92431d.getItem(i16);
        emojiSortFragment.f92433f.onMove(i16, i17);
        emojiSortFragment.f92431d.remove(iVar);
        emojiSortFragment.f92431d.insert(iVar, i17);
        emojiSortFragment.f92436i = -1;
    }
}
