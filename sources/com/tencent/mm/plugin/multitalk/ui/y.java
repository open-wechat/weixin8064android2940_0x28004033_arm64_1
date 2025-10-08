package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.plugin.multitalk.model.e3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f141589d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f141590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(int i16, b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f141589d = i16;
        this.f141590e = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f141589d, this.f141590e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r73.f fVarGa = e3.ga();
        int i16 = this.f141589d;
        fVarGa.N(i16, true);
        this.f141590e.C3(i16 == 1);
        return f0.f319900a;
    }
}
