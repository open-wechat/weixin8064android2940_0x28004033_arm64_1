package com.tencent.mm.plugin.fts;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fs2.c f130015d;

    /* renamed from: e */
    public final /* synthetic */ b0 f130016e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(fs2.c cVar, b0 b0Var) {
        super(0);
        this.f130015d = cVar;
        this.f130016e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("add base search task:");
        fs2.c cVar = this.f130015d;
        sb6.append(cVar.getName());
        m2.j("MicroMsg.FTS.FTSThreadPoolQueue", sb6.toString(), null);
        b0 b0Var = this.f130016e;
        b0.f(b0Var).add(cVar);
        b0Var.h();
        return oh5.f0.f319900a;
    }
}
