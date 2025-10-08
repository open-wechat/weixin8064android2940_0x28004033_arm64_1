package jr0;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282437d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f282438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z7 f282439f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f282439f = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a5 a5Var = new a5(this.f282439f, continuation);
        a5Var.f282438e = obj;
        return a5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f282437d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f282438e;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new z4(this.f282439f, null), 2, null);
            fr0.d dVar = this.f282439f.f283105p0;
            if (dVar != null) {
                dVar.onResume();
            }
            zj0.p0 p0Var = this.f282439f.H;
            if (p0Var != null) {
                this.f282437d = 1;
                obj = p0Var.F0(this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            z7 z7Var = this.f282439f;
            v vVar = v.f282944f;
            ReentrantLock reentrantLock = z7.P1;
            z7Var.j0(vVar);
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        z7 z7Var2 = this.f282439f;
        v vVar2 = v.f282944f;
        ReentrantLock reentrantLock2 = z7.P1;
        z7Var2.j0(vVar2);
        return oh5.f0.f319900a;
    }
}
