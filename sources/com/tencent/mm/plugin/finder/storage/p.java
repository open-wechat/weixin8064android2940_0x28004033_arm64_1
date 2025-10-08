package com.tencent.mm.plugin.finder.storage;

import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;

/* loaded from: classes2.dex */
public final class p extends f70 {

    /* renamed from: e */
    public final boolean f120199e;

    /* renamed from: f */
    public final String f120200f;

    /* renamed from: g */
    public final uo2.a f120201g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(int i16, BaseFinderFeedLoader baseFinderFeedLoader, boolean z16, String username, uo2.a atFeedState) {
        super(i16, baseFinderFeedLoader, z16, username);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(atFeedState, "atFeedState");
        this.f120199e = z16;
        this.f120200f = username;
        this.f120201g = atFeedState;
    }

    @Override // com.tencent.mm.plugin.finder.storage.jd0
    public c75.s b(di5.l lVar) {
        return new FinderAtFeedManagerLayoutConfig$getItemConvertFactory$1(this, lVar);
    }
}
