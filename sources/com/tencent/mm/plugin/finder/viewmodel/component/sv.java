package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.autogen.events.FeedPostProgressEvent;

/* loaded from: classes2.dex */
public final class sv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostRemindUIC f127805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FeedPostProgressEvent f127806e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv(FinderPostRemindUIC finderPostRemindUIC, FeedPostProgressEvent feedPostProgressEvent) {
        super(0);
        this.f127805d = finderPostRemindUIC;
        this.f127806e = feedPostProgressEvent;
    }

    @Override // di5.a
    public Object invoke() {
        sf2.q4 q4Var;
        int i16 = this.f127806e.f51597g.f213015b;
        FinderPostRemindUIC finderPostRemindUIC = this.f127805d;
        finderPostRemindUIC.getClass();
        sf2.r4 r4Var = i16 == 100 ? sf2.r4.f355568g : sf2.r4.f355567f;
        sf2.y1 y1Var = finderPostRemindUIC.f125597e;
        if (y1Var != null && (q4Var = y1Var.f355684i) != null) {
            q4Var.f355535b = finderPostRemindUIC.f125598f;
            q4Var.f355536c = r4Var;
            q4Var.f355537d = i16;
        }
        finderPostRemindUIC.F3();
        return oh5.f0.f319900a;
    }
}
