package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class ob implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ vb f117195a;

    public ob(vb vbVar) {
        this.f117195a = vbVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f117195a.B3().requestRefresh();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f117195a.B3(), false, 1, null);
    }
}
