package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import wq4.h40;

/* loaded from: classes.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedLiveNoticeView f125122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h40 f125123e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f125124f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(FinderFeedLiveNoticeView finderFeedLiveNoticeView, h40 h40Var, String str) {
        super(0);
        this.f125122d = finderFeedLiveNoticeView;
        this.f125123e = h40Var;
        this.f125124f = str;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = bv4.n0.c(s00.x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = this.f125122d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s00.x0.Ib((s00.x0) mVarC, context, this.f125123e, null, this.f125124f, "1", 4, null);
        return oh5.f0.f319900a;
    }
}
