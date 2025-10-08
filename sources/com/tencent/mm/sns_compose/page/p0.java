package com.tencent.mm.sns_compose.page;

import android.content.Context;

/* loaded from: classes4.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f183078d;

    /* renamed from: e */
    public final /* synthetic */ p1 f183079e;

    /* renamed from: f */
    public final /* synthetic */ kotlinx.coroutines.x0 f183080f;

    /* renamed from: g */
    public final /* synthetic */ iu4.t f183081g;

    /* renamed from: h */
    public final /* synthetic */ androidx.paging.compose.e f183082h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(Context context, p1 p1Var, kotlinx.coroutines.x0 x0Var, iu4.t tVar, androidx.paging.compose.e eVar) {
        super(0);
        this.f183078d = context;
        this.f183079e = p1Var;
        this.f183080f = x0Var;
        this.f183081g = tVar;
        this.f183082h = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f183078d;
        iu4.t item = this.f183081g;
        o0 o0Var = new o0(context, item, this.f183082h);
        kotlin.jvm.internal.o.g(context, "context");
        p1 withTaViewModel = this.f183079e;
        kotlin.jvm.internal.o.g(withTaViewModel, "withTaViewModel");
        kotlinx.coroutines.x0 rememberScope = this.f183080f;
        kotlin.jvm.internal.o.g(rememberScope, "rememberScope");
        kotlin.jvm.internal.o.g(item, "item");
        if ((item.f272590k & 64) > 0) {
            s0.o(context, withTaViewModel, rememberScope, item);
        } else {
            o0Var.invoke();
        }
        return oh5.f0.f319900a;
    }
}
