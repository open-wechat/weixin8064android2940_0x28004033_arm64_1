package com.tencent.mm.plugin.finder.member.all;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class o implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ q f114177a;

    public o(q qVar) {
        this.f114177a = qVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f114177a.f114180e.f114165f, false, 1, null);
    }
}
