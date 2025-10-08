package com.tencent.mm.plugin.finder.member.preview;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f114301d;

    public g(FinderRefreshLayout finderRefreshLayout) {
        this.f114301d = finderRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f114301d.c();
    }
}
