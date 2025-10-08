package com.tencent.mm.plugin.finder.service;

import pp2.r9;

/* loaded from: classes2.dex */
public final class u3 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f118787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t32.x1 f118788e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(r9 r9Var, t32.x1 x1Var) {
        super(4);
        this.f118787d = r9Var;
        this.f118788e = x1Var;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        r9 r9Var = this.f118787d;
        String field_sessionId = this.f118788e.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        r9Var.a(field_sessionId, ((Boolean) obj).booleanValue(), ((Number) obj2).intValue(), ((Number) obj3).intValue(), (String) obj4);
        return oh5.f0.f319900a;
    }
}
