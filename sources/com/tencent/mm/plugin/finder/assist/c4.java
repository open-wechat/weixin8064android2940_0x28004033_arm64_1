package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f96578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f96579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f96580f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f96581g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(kotlin.jvm.internal.f0 f0Var, Context context, int i16, float f16, Continuation continuation) {
        super(2, continuation);
        this.f96578d = f0Var;
        this.f96579e = context;
        this.f96580f = i16;
        this.f96581g = f16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c4(this.f96578d, this.f96579e, this.f96580f, this.f96581g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c4 c4Var = (c4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f96578d.f292775d = g4.f96694a.e(this.f96579e, this.f96580f, this.f96581g);
        return oh5.f0.f319900a;
    }
}
