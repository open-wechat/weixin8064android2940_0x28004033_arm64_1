package com.tencent.mm.plugin.finder.feed.ui;

import wq4.ec3;

/* loaded from: classes7.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.q f104002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f104003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ec3 f104004f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(di5.q qVar, com.tencent.mm.modelbase.f fVar, ec3 ec3Var) {
        super(0);
        this.f104002d = qVar;
        this.f104003e = fVar;
        this.f104004f = ec3Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.modelbase.f fVar = this.f104003e;
        this.f104002d.invoke(Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), this.f104004f);
        return oh5.f0.f319900a;
    }
}
