package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282506e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282506e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f282506e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.q2 q2VarRelease;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282505d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vr0.b bVar = vr0.b.f385589a;
            z7 z7Var = this.f282506e;
            ReentrantLock reentrantLock = z7.P1;
            bVar.b((di5.a) ((oh5.n) z7Var.G).getValue());
            zj0.p0 p0Var = this.f282506e.H;
            if (p0Var == null || (q2VarRelease = p0Var.release()) == null) {
                return null;
            }
            z7 z7Var2 = this.f282506e;
            this.f282505d = 1;
            if (z7Var2.T(q2VarRelease, "ReleaseMaasManager", this) == aVar) {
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
