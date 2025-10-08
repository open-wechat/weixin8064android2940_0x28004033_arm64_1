package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class w2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225363d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f225364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f225365f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225365f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w2 w2Var = new w2(this.f225365f, continuation);
        w2Var.f225364e = obj;
        return w2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w2) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225363d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f225364e;
            v2 v2Var = new v2(this.f225365f, null);
            this.f225363d = 1;
            if (((l2.q0) a0Var).v(v2Var, this) == aVar) {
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
