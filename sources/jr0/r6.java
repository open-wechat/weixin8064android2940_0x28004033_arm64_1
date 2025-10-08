package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282875d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282876e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ zj0.p0 f282877f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yq0.i2 f282878g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r6(z7 z7Var, zj0.p0 p0Var, yq0.i2 i2Var, Continuation continuation) {
        super(2, continuation);
        this.f282876e = z7Var;
        this.f282877f = p0Var;
        this.f282878g = i2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r6(this.f282876e, this.f282877f, this.f282878g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282875d;
        z7 z7Var = this.f282876e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f282875d = 1;
            ReentrantLock reentrantLock = z7.P1;
            if (z7Var.B(this.f282877f, this.f282878g, this) == aVar) {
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
