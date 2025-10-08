package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public final class pa implements xm2.f7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ua f102864a;

    public pa(ua uaVar) {
        this.f102864a = uaVar;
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
        return this.f102864a.f101166n.getRecyclerView();
    }

    @Override // xm2.f7
    public DataBuffer getData() {
        return this.f102864a.u().f103191e.getDataListJustForAdapter();
    }
}
