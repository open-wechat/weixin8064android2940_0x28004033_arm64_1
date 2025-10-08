package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;

/* loaded from: classes2.dex */
public final class j0 implements xm2.f7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f101157a;

    public j0(l0 l0Var) {
        this.f101157a = l0Var;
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
        r0 r0Var = this.f101157a.f101373g;
        kotlin.jvm.internal.o.d(r0Var);
        return r0Var.getRecyclerView();
    }

    @Override // xm2.f7
    public DataBuffer getData() {
        return this.f101157a.t();
    }
}
