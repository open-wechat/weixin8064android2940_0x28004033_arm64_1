package com.tencent.mm.plugin.finder.feed.ui;

import wq4.wk5;

/* loaded from: classes7.dex */
public final class q8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f104653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f104654e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wk5 f104655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(di5.q qVar, com.tencent.mm.modelbase.f fVar, wk5 wk5Var) {
        super(0);
        this.f104653d = qVar;
        this.f104654e = fVar;
        this.f104655f = wk5Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.f fVar = this.f104654e;
        this.f104653d.invoke(Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), this.f104655f);
        return oh5.f0.f319900a;
    }
}
