package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class bi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f121287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f121288e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi(FinderShareFeedRelUI finderShareFeedRelUI, sf2.j5 j5Var) {
        super(0);
        this.f121287d = finderShareFeedRelUI;
        this.f121288e = j5Var;
    }

    @Override // di5.a
    public Object invoke() {
        FinderShareFeedRelUI finderShareFeedRelUI = this.f121287d;
        com.tencent.mm.plugin.finder.feed.v8 v8Var = finderShareFeedRelUI.B;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        String strO0 = finderShareFeedRelUI.D1;
        if (strO0 == null) {
            b32.s1 contact = ((BaseFinderFeed) this.f121288e).getContact();
            strO0 = contact != null ? contact.O0() : null;
            if (strO0 == null) {
                strO0 = "";
            }
        }
        v8Var.w(true, false, strO0, null);
        return oh5.f0.f319900a;
    }
}
