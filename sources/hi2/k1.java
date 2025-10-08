package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ androidx.recyclerview.widget.c0 f261830d;

    /* renamed from: e */
    public final /* synthetic */ p1 f261831e;

    /* renamed from: f */
    public final /* synthetic */ int f261832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(androidx.recyclerview.widget.c0 c0Var, p1 p1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f261830d = c0Var;
        this.f261831e = p1Var;
        this.f261832f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f261830d, this.f261831e, this.f261832f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k1 k1Var = (k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f261830d.a(new j1(this.f261831e, this.f261832f));
        return oh5.f0.f319900a;
    }
}
