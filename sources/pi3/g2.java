package pi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f327586d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q2 f327587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f327587e = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g2(this.f327587e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f327586d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f327587e;
            kotlinx.coroutines.flow.e3 e3VarB = kotlinx.coroutines.flow.l.b(q2Var.E().f335958m);
            f2 f2Var = new f2(q2Var);
            this.f327586d = 1;
            if (((kotlinx.coroutines.flow.k2) e3VarB).a(f2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
