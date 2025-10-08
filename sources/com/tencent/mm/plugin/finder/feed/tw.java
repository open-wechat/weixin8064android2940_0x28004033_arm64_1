package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public final class tw implements xm2.f7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ or f103264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ yx f103265b;

    public tw(or orVar, yx yxVar) {
        this.f103264a = orVar;
        this.f103265b = yxVar;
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
        return ((gz) this.f103264a).getRecyclerView();
    }

    @Override // xm2.f7
    public DataBuffer getData() {
        return this.f103265b.C.getDataListJustForAdapter();
    }
}
