package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n f102213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar) {
        super(0);
        this.f102213d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3("FinderAdInfoPreLoader", new i(this.f102213d));
        q3Var.setLogging(false);
        return q3Var;
    }
}
