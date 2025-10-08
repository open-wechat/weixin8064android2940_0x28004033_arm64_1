package com.tencent.mm.plugin.finder.feed.model;

import wq4.p11;

/* loaded from: classes2.dex */
public final class h8 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ us4.n f102059a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j8 f102060b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f102061c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p11 f102062d;

    public h8(us4.n nVar, j8 j8Var, int i16, p11 p11Var) {
        this.f102059a = nVar;
        this.f102060b = j8Var;
        this.f102061c = i16;
        this.f102062d = p11Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.d(fVar);
        this.f102059a.a(this.f102060b.d(this.f102061c, this.f102062d, fVar));
        return oh5.f0.f319900a;
    }
}
