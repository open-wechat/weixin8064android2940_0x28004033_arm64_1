package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;

/* loaded from: classes10.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiMineListFragment f92509d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(EmojiMineListFragment emojiMineListFragment) {
        super(0);
        this.f92509d = emojiMineListFragment;
    }

    @Override // di5.a
    public Object invoke() {
        Context contextRequireContext = this.f92509d.requireContext();
        kotlin.jvm.internal.o.f(contextRequireContext, "requireContext(...)");
        return new qu1.f(new qu1.j(contextRequireContext, 24, 7));
    }
}
