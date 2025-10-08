package com.tencent.mm.plugin.finder.profile.widget;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f117720d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f117721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f117721e = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i0 i0Var = new i0(this.f117721e, continuation);
        i0Var.f117720d = obj;
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i0 i0Var = (i0) create((IResponse) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        IResponse iResponse = (IResponse) this.f117720d;
        if (iResponse.getErrType() == 0 && iResponse.getErrCode() == 0) {
            ah0.v.V(new h0(this.f117721e, iResponse));
        }
        return oh5.f0.f319900a;
    }
}
