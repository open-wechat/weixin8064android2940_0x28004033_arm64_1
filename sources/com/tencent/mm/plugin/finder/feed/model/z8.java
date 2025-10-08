package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes2.dex */
public final class z8 implements com.tencent.mm.plugin.finder.feed.model.internal.n0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pj0.r f102639e;

    public z8(com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, pj0.r rVar) {
        this.f102638d = n0Var;
        this.f102639e = rVar;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.n0
    public void onFetchDone(IResponse response) {
        kotlin.jvm.internal.o.g(response, "response");
        this.f102638d.onFetchDone(response);
        this.f102639e.b(pj0.u.f327774f);
    }
}
