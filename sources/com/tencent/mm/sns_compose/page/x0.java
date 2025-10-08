package com.tencent.mm.sns_compose.page;

import j1.u2;

/* loaded from: classes12.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f183127d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u2 f183128e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f183129f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(String str, u2 u2Var, int i16) {
        super(2);
        this.f183127d = str;
        this.f183128e = u2Var;
        this.f183129f = i16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i16 = this.f183129f | 1;
        j1.b(this.f183127d, this.f183128e, (j1.o) obj, i16);
        return oh5.f0.f319900a;
    }
}
