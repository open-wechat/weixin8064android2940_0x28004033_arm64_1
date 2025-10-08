package h1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class s2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f257677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f257678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x2 f257679f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(float f16, x2 x2Var, Continuation continuation) {
        super(2, continuation);
        this.f257678e = f16;
        this.f257679f = x2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s2 s2Var = new s2(this.f257678e, this.f257679f, continuation);
        s2Var.f257677d = obj;
        return s2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s2 s2Var = (s2) create((x0.u0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((x0.j) ((x0.u0) this.f257677d)).f418787a.f418808a.invoke(Float.valueOf(this.f257678e - ((Number) ((j1.p4) this.f257679f.f257882g).getValue()).floatValue()));
        return oh5.f0.f319900a;
    }
}
