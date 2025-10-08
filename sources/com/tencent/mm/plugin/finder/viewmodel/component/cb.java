package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.FinderEmojiListLoader;
import com.tencent.mm.plugin.finder.feed.ui.FinderEmojiSelectUI;

/* loaded from: classes9.dex */
public final class cb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f125973d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(FinderEmojiListUIC finderEmojiListUIC) {
        super(0);
        this.f125973d = finderEmojiListUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderEmojiListUIC finderEmojiListUIC = this.f125973d;
        return new FinderEmojiListLoader(finderEmojiListUIC.f125512q, finderEmojiListUIC.getActivity() instanceof FinderEmojiSelectUI);
    }
}
