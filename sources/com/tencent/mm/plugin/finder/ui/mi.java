package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class mi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121833d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi(FinderShareFeedRelUI finderShareFeedRelUI) {
        super(0);
        this.f121833d = finderShareFeedRelUI;
    }

    @Override // di5.a
    public Object invoke() {
        b32.s1 contact;
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121833d;
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        String strO0 = finderShareFeedRelUI.D1;
        if (strO0 == null) {
            BaseFinderFeed baseFinderFeed = finderShareFeedRelUI.S;
            strO0 = (baseFinderFeed == null || (contact = baseFinderFeed.getContact()) == null) ? null : contact.O0();
            if (strO0 == null) {
                strO0 = "";
            }
        }
        v8Var.w(true, false, strO0, null);
        return oh5.f0.f319900a;
    }
}
