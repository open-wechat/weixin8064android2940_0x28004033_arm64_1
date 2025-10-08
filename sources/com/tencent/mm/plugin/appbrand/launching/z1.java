package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;

/* loaded from: classes8.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.k6 f80556d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(com.tencent.mm.plugin.appbrand.k6 k6Var) {
        super(1);
        this.f80556d = k6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ICommLibReader it = (ICommLibReader) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f80556d.Z1(it);
        return oh5.f0.f319900a;
    }
}
