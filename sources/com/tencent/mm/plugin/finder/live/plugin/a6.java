package com.tencent.mm.plugin.finder.live.plugin;

import wq4.db1;

/* loaded from: classes3.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f105926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ db1 f105927e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(b6 b6Var, db1 db1Var) {
        super(0);
        this.f105926d = b6Var;
        this.f105927e = db1Var;
    }

    @Override // di5.a
    public Object invoke() {
        md2.k4 k4Var = md2.k4.f304092a;
        b6 b6Var = this.f105926d;
        if (!k4Var.e2(b6Var.f106056e, null)) {
            b6Var.b(this.f105927e);
        }
        return oh5.f0.f319900a;
    }
}
