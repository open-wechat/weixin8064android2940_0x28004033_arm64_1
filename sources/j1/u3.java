package j1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f275811d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f275812e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f275813f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q2 f275814g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(di5.q qVar, q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f275813f = qVar;
        this.f275814g = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u3 u3Var = new u3(this.f275813f, this.f275814g, continuation);
        u3Var.f275812e = obj;
        return u3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f275811d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f275812e;
            this.f275811d = 1;
            if (this.f275813f.invoke(x0Var, this.f275814g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
