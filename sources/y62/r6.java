package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f431600d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(j7 j7Var, Continuation continuation) {
        super(2, continuation);
        this.f431600d = j7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r6(this.f431600d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        j7 j7Var = this.f431600d;
        qb2.dd ddVarC3 = j7Var.C3();
        if (ddVarC3 == null) {
            return null;
        }
        ((qb2.e4) ddVarC3).P(System.currentTimeMillis(), new q6(j7Var));
        return oh5.f0.f319900a;
    }
}
