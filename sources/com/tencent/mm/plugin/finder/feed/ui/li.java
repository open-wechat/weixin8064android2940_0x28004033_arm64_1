package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.plugin.finder.presenter.contract.FinderSelfHistoryContract;

/* loaded from: classes2.dex */
public final class li extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderSelfHistoryContentFragment f104513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(FinderSelfHistoryContentFragment finderSelfHistoryContentFragment) {
        super(1);
        this.f104513d = finderSelfHistoryContentFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.feed.model.z7 it = (com.tencent.mm.plugin.finder.feed.model.z7) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderSelfHistoryContract.PlayHistoryViewCallback playHistoryViewCallback = this.f104513d.f103792w;
        if (playHistoryViewCallback != null) {
            playHistoryViewCallback.Q();
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }
}
