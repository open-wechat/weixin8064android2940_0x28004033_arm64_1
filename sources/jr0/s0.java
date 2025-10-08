package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282891d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282892e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282892e = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s0(this.f282892e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282891d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fr0.d dVar = this.f282892e.f283105p0;
            if (dVar != null) {
                dVar.onPause();
            }
            zj0.p0 p0Var = this.f282892e.H;
            if (p0Var != null) {
                this.f282891d = 1;
                obj = zj0.p0.K(p0Var, false, this, 1, null);
                if (obj == aVar) {
                    return aVar;
                }
            }
            z7 z7Var = this.f282892e;
            v vVar = v.f282946h;
            ReentrantLock reentrantLock = z7.P1;
            z7Var.j0(vVar);
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        z7 z7Var2 = this.f282892e;
        v vVar2 = v.f282946h;
        ReentrantLock reentrantLock2 = z7.P1;
        z7Var2.j0(vVar2);
        return oh5.f0.f319900a;
    }
}
