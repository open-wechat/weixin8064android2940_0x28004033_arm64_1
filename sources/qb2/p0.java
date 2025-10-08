package qb2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f334763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f334764e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(m82.h hVar, Continuation continuation, e4 e4Var) {
        super(2, continuation);
        this.f334763d = hVar;
        this.f334764e = e4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f334763d, continuation, this.f334764e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f334763d).f303333b).f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f334764e.f334293d, "[cancelGiftText] errCode = " + jVar.f23798f + ", errType = " + jVar.f23797e, null);
        }
        return oh5.f0.f319900a;
    }
}
