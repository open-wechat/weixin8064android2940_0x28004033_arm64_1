package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f126857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f126858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f126858e = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f126858e, continuation);
        k0Var.f126857d = obj;
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k0 k0Var = (k0) create((IResponse) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        IResponse iResponse = (IResponse) this.f126857d;
        com.tencent.mm.protobuf.g lastBuffer = iResponse.getLastBuffer();
        r0 r0Var = this.f126858e;
        r0Var.f127580r = lastBuffer;
        kotlinx.coroutines.l.d(r0Var.getMainScope(), null, null, new j0(iResponse.getErrType() == 0 && iResponse.getErrCode() == 0, iResponse, r0Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
