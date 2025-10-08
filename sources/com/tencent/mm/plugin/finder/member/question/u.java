package com.tencent.mm.plugin.finder.member.question;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class u implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ w f114435a;

    public u(w wVar) {
        this.f114435a = wVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f114435a.f114447e.f114422f, false, 1, null);
    }
}
