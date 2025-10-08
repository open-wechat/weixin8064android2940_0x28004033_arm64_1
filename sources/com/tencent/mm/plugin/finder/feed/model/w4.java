package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFeedLoader f102549d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f102550e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(FinderMemberFeedLoader finderMemberFeedLoader, IResponse iResponse) {
        super(0);
        this.f102549d = finderMemberFeedLoader;
        this.f102550e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f102549d.f101649g;
        if (lVar != null) {
            lVar.invoke(this.f102550e);
        }
        return oh5.f0.f319900a;
    }
}
