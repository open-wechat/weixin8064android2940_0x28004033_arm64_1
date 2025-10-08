package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class a2 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ g2 f116586a;

    public a2(g2 g2Var) {
        this.f116586a = g2Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f116586a.B3().requestRefresh();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f116586a.B3(), false, 1, null);
    }
}
