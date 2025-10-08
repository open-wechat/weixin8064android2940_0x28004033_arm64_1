package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class sr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f103171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f103172e;

    public sr(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16) {
        this.f103171d = refreshLoadMoreLayout;
        this.f103172e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f103171d.L(this.f103172e);
    }
}
