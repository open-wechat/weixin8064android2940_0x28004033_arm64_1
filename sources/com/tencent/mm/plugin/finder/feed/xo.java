package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public final class xo implements xm2.f7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp f105229a;

    public xo(gp gpVar) {
        this.f105229a = gpVar;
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
        tp tpVar = this.f105229a.f100977u;
        kotlin.jvm.internal.o.d(tpVar);
        return tpVar.getRecyclerView();
    }

    @Override // xm2.f7
    public DataBuffer getData() {
        return this.f105229a.n().getDataList();
    }
}
