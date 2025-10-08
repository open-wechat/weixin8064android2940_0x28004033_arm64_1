package com.tencent.mm.plugin.finder.feed.model.internal;

import androidx.recyclerview.widget.o1;

/* loaded from: classes2.dex */
public final class b implements o1 {

    /* renamed from: a */
    public final /* synthetic */ BaseFeedLoader f102093a;

    public b(BaseFeedLoader baseFeedLoader) {
        this.f102093a = baseFeedLoader;
    }

    @Override // androidx.recyclerview.widget.o1
    public void a(int i16, int i17, Object obj) {
        this.f102093a.getDispatcher().c(i16, i17, obj);
    }

    @Override // androidx.recyclerview.widget.o1
    public void b(int i16, int i17) {
        this.f102093a.getDispatcher().d(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void c(int i16, int i17) {
        this.f102093a.getDispatcher().e(i16, i17);
    }

    @Override // androidx.recyclerview.widget.o1
    public void d(int i16, int i17) {
    }
}
