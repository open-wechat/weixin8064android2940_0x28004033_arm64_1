package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f325219d;

    /* renamed from: e */
    public final /* synthetic */ l8 f325220e;

    /* renamed from: f */
    public final /* synthetic */ boolean f325221f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(l8 l8Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f325220e = l8Var;
        this.f325221f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        x7 x7Var = new x7(this.f325220e, this.f325221f, continuation);
        x7Var.f325219d = obj;
        return x7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x7 x7Var = (x7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        x7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f325219d;
        boolean z16 = this.f325221f;
        l8 l8Var = this.f325220e;
        l8Var.k4(true, new v7(kotlinx.coroutines.l.d(x0Var, null, null, new w7(l8Var, z16, null), 3, null)));
        return oh5.f0.f319900a;
    }
}
