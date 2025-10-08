package com.tencent.mm.plugin.finder.nearby.video;

import s65.o3;
import s65.q3;

/* loaded from: classes9.dex */
public final class v extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f115287a;

    public v(d0 d0Var) {
        this.f115287a = d0Var;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f115287a.f115240f.onLoadMore();
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        this.f115287a.f115240f.onRefresh();
    }

    @Override // s65.o3
    public void e(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f115287a.f115240f.onRefreshEnd(reason);
    }
}
