package com.tencent.mm.plugin.finder.search;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import xm2.f7;

/* loaded from: classes2.dex */
public final class z1 implements f7 {

    /* renamed from: a */
    public final /* synthetic */ FinderFeedSearchUI f118550a;

    public z1(FinderFeedSearchUI finderFeedSearchUI) {
        this.f118550a = finderFeedSearchUI;
    }

    @Override // xm2.f7
    public boolean a() {
        return true;
    }

    @Override // xm2.f7
    public ym2.a0 b() {
        return new ym2.n();
    }

    @Override // xm2.f7
    public boolean c() {
        return true;
    }

    @Override // xm2.f7
    public RecyclerView d() {
        RecyclerView recyclerView = this.f118550a.L;
        if (recyclerView != null) {
            return recyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    @Override // xm2.f7
    public DataBuffer getData() {
        return this.f118550a.f118119z;
    }
}
