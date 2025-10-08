package com.tencent.mm.sns_compose.page;

import android.content.Context;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ iu4.t f183026d;

    /* renamed from: e */
    public final /* synthetic */ Context f183027e;

    /* renamed from: f */
    public final /* synthetic */ p1 f183028f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.x0 f183029g;

    /* renamed from: h */
    public final /* synthetic */ androidx.paging.compose.e f183030h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(iu4.t tVar, Context context, p1 p1Var, kotlinx.coroutines.x0 x0Var, androidx.paging.compose.e eVar) {
        super(1);
        this.f183026d = tVar;
        this.f183027e = context;
        this.f183028f = p1Var;
        this.f183029g = x0Var;
        this.f183030h = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        iu4.t tVar = this.f183026d;
        int i16 = tVar.f272590k & 64;
        Context context = this.f183027e;
        if (i16 > 0) {
            s0.o(context, this.f183028f, this.f183029g, tVar);
        } else {
            hu4.b bVar = hu4.b.f265249a;
            bVar.c(context, tVar.f272584e, bVar.l().equals(tVar.f272580a), s0.m(it, this.f183030h));
        }
        return oh5.f0.f319900a;
    }
}
