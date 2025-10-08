package com.tencent.mm.zoomimage.subsampling.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class j1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f201594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ va5.m f201595e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(v1 v1Var, va5.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f201594d = v1Var;
        this.f201595e = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j1(this.f201594d, this.f201595e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        v1 v1Var = this.f201594d;
        va5.m mVar = this.f201595e;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(v1Var.f201748c.a(mVar.f380717b, mVar.f380718c));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return Result.m310boximpl(objM311constructorimpl);
    }
}
