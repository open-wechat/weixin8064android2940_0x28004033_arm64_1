package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f283031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f283032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yq0.b3 f283033g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(z7 z7Var, zj0.p0 p0Var, yq0.b3 b3Var, Continuation continuation) {
        super(2, continuation);
        this.f283031e = z7Var;
        this.f283032f = p0Var;
        this.f283033g = b3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x6(this.f283031e, this.f283032f, this.f283033g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283030d;
        z7 z7Var = this.f283031e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f283030d = 1;
            ReentrantLock reentrantLock = z7.P1;
            if (z7Var.C(this.f283032f, this.f283033g, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        v vVar = v.f282944f;
        ReentrantLock reentrantLock2 = z7.P1;
        z7Var.j0(vVar);
        return oh5.f0.f319900a;
    }
}
