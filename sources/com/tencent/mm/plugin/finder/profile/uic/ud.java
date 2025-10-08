package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class ud extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ de f117385a;

    public ud(de deVar) {
        this.f117385a = deVar;
    }

    @Override // s65.o3
    public void b(int i16) {
        BaseFeedLoader.requestLoadMore$default(this.f117385a.B3(), false, 1, null);
    }
}
