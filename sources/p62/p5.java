package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class p5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f325047d;

    /* renamed from: e */
    public final /* synthetic */ l8 f325048e;

    /* renamed from: f */
    public final /* synthetic */ rv1 f325049f;

    /* renamed from: g */
    public final /* synthetic */ Integer f325050g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p5(l8 l8Var, rv1 rv1Var, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f325048e = l8Var;
        this.f325049f = rv1Var;
        this.f325050g = num;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p5 p5Var = new p5(this.f325048e, this.f325049f, this.f325050g, continuation);
        p5Var.f325047d = obj;
        return p5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p5 p5Var = (p5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f325047d;
        Integer num = this.f325050g;
        l8 l8Var = this.f325048e;
        l8Var.k4(true, new n5(kotlinx.coroutines.l.d(x0Var, null, null, new o5(l8Var, this.f325049f, num, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
