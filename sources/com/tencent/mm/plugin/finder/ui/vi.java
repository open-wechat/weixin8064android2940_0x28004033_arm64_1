package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class vi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122199d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vi(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f122199d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        b32.s1 contact;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f122199d;
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        BaseFinderFeed baseFinderFeed = finderShareFeedRelUI.S;
        v8Var.w(false, true, (baseFinderFeed == null || (contact = baseFinderFeed.getContact()) == null) ? "" : contact.O0(), null);
        return oh5.f0.f319900a;
    }
}
