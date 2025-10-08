package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class m6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282723f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yq0.r1 f282724g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(z7 z7Var, zj0.p0 p0Var, yq0.r1 r1Var, Continuation continuation) {
        super(2, continuation);
        this.f282722e = z7Var;
        this.f282723f = p0Var;
        this.f282724g = r1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m6(this.f282722e, this.f282723f, this.f282724g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282721d;
        z7 z7Var = this.f282722e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282721d = 1;
            ReentrantLock reentrantLock = z7.P1;
            if (z7Var.A(this.f282723f, this.f282724g, this) == aVar) {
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
