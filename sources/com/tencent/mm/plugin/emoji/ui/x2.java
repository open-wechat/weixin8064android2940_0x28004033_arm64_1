package com.tencent.mm.plugin.emoji.ui;

/* loaded from: classes10.dex */
public class x2 implements q55.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiSortFragment f93027a;

    public x2(EmojiSortFragment emojiSortFragment) {
        this.f93027a = emojiSortFragment;
    }

    @Override // q55.s
    public void remove(int i16) {
        ot1.k kVar = this.f93027a.f92431d;
        kVar.remove((qu1.i) kVar.getItem(i16));
    }
}
