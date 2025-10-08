package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes9.dex */
public final class bb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f125853d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb(FinderEmojiListUIC finderEmojiListUIC) {
        super(0);
        this.f125853d = finderEmojiListUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderEmojiListUIC finderEmojiListUIC = this.f125853d;
        FinderRefreshLayout rlLayout = finderEmojiListUIC.getRlLayout();
        kotlin.jvm.internal.o.f(rlLayout, "access$getRlLayout(...)");
        return new ab(finderEmojiListUIC, rlLayout);
    }
}
