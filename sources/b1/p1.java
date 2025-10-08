package b1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x0.p2;

/* loaded from: classes12.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r1 f10769d;

    /* renamed from: e */
    public final /* synthetic */ int f10770e;

    /* renamed from: f */
    public final /* synthetic */ int f10771f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(r1 r1Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f10769d = r1Var;
        this.f10770e = i16;
        this.f10771f = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f10769d, this.f10770e, this.f10771f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p1 p1Var = (p1) create((p2) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f10769d.h(this.f10770e, this.f10771f);
        return oh5.f0.f319900a;
    }
}
