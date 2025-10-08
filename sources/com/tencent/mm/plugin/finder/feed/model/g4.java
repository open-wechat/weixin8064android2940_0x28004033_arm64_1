package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var) {
        super(0);
        this.f102016d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        i4 i4Var = new i4(0, 0, "", false, 8, null);
        i4Var.setHasMore(false);
        this.f102016d.onFetchDone(i4Var);
        return oh5.f0.f319900a;
    }
}
