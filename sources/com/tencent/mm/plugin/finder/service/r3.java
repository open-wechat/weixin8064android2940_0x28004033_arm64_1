package com.tencent.mm.plugin.finder.service;

import pp2.r9;

/* loaded from: classes2.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f118750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(r9 r9Var) {
        super(5);
        this.f118750d = r9Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        String sessionIdServer = (String) obj;
        kotlin.jvm.internal.o.g(sessionIdServer, "sessionIdServer");
        this.f118750d.a(sessionIdServer, ((Boolean) obj2).booleanValue(), ((Number) obj3).intValue(), ((Number) obj4).intValue(), (String) obj5);
        return oh5.f0.f319900a;
    }
}
