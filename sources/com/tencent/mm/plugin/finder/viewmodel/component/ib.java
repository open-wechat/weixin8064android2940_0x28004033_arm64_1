package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class ib extends androidx.recyclerview.widget.t0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f126635b;

    public ib(FinderEmojiListUIC finderEmojiListUIC) {
        this.f126635b = finderEmojiListUIC;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        WxRecyclerAdapter wxRecyclerAdapter = this.f126635b.f125511p;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.getItemViewType(i16) == sf2.n0.class.getName().hashCode() ? 1 : 3;
        }
        kotlin.jvm.internal.o.o("emojiAdapter");
        throw null;
    }
}
