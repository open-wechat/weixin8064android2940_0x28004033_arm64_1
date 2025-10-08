package com.tencent.mm.zoomimage.subsampling.internal;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f201780d;

    /* renamed from: e */
    public final /* synthetic */ m0 f201781e;

    /* renamed from: f */
    public final /* synthetic */ va5.k f201782f;

    /* renamed from: g */
    public final /* synthetic */ long f201783g;

    /* renamed from: h */
    public final /* synthetic */ String f201784h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(m0 m0Var, va5.k kVar, long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f201781e = m0Var;
        this.f201782f = kVar;
        this.f201783g = j16;
        this.f201784h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f201781e, this.f201782f, this.f201783g, this.f201784h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f201780d;
        m0 m0Var = this.f201781e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wa5.k kVar = m0Var.f201616b;
            va5.k kVar2 = this.f201782f;
            long j16 = this.f201783g;
            List list = m0Var.f201635u;
            this.f201780d = 1;
            objB = q0.b(kVar, kVar2, j16, list, this);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objB = ((Result) obj).getValue();
        }
        boolean zM317isFailureimpl = Result.m317isFailureimpl(objB);
        oh5.f0 f0Var = oh5.f0.f319900a;
        va5.k kVar3 = this.f201782f;
        String str = this.f201784h;
        if (zM317isFailureimpl && !(Result.m314exceptionOrNullimpl(objB) instanceof CancellationException) && !(Result.m314exceptionOrNullimpl(objB) instanceof CancellationException)) {
            m0Var.f201616b.a(new w(m0Var, str, objB, kVar3));
            return f0Var;
        }
        ResultKt.throwOnFailure(objB);
        v0 v0Var = (v0) objB;
        va5.c cVar = kVar3.f380711b;
        if (cVar == null) {
            cVar = v0Var.f201745m;
        }
        va5.c cVar2 = cVar;
        m0Var.f201636v = cVar2;
        m0Var.f201622h = v0Var;
        ((ya5.b) m0Var.f201617c).a(cVar2.f380701a);
        m0 m0Var2 = this.f201781e;
        m0Var2.f201616b.a(new x(m0Var2, this.f201784h, this.f201783g, cVar2, this.f201782f));
        m0Var.d(str);
        m0Var.g(str);
        return f0Var;
    }
}
