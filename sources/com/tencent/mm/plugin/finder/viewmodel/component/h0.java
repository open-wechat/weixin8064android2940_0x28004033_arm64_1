package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f126504d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f126505e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f126505e = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h0 h0Var = new h0(this.f126505e, continuation);
        h0Var.f126504d = obj;
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((IResponse) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        IResponse iResponse = (IResponse) this.f126504d;
        com.tencent.mm.protobuf.g lastBuffer = iResponse.getLastBuffer();
        r0 r0Var = this.f126505e;
        r0Var.f127580r = lastBuffer;
        kotlinx.coroutines.l.d(r0Var.getMainScope(), null, null, new g0(iResponse.getErrType() == 0 && iResponse.getErrCode() == 0, r0Var, iResponse, null), 3, null);
        return oh5.f0.f319900a;
    }
}
