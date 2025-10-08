package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class cd implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ ld f116662a;

    public cd(ld ldVar) {
        this.f116662a = ldVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f116662a.B3().requestRefresh();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f116662a.B3(), false, 1, null);
    }
}
