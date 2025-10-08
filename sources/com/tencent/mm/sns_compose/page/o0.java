package com.tencent.mm.sns_compose.page;

import android.content.Context;

/* loaded from: classes4.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f183068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ iu4.t f183069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.paging.compose.e f183070f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(Context context, iu4.t tVar, androidx.paging.compose.e eVar) {
        super(0);
        this.f183068d = context;
        this.f183069e = tVar;
        this.f183070f = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        hu4.b bVar = hu4.b.f265249a;
        iu4.t tVar = this.f183069e;
        int i16 = tVar.f272584e;
        boolean zEquals = bVar.l().equals(tVar.f272580a);
        String Id = ((iu4.s) tVar).f272579l.f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        bVar.c(this.f183068d, i16, zEquals, s0.m(Id, this.f183070f));
        return oh5.f0.f319900a;
    }
}
