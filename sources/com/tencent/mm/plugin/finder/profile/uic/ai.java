package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class ai extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ hi f116605a;

    public ai(hi hiVar) {
        this.f116605a = hiVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        BaseFeedLoader.requestLoadMore$default(this.f116605a.C3(), false, 1, null);
    }
}
